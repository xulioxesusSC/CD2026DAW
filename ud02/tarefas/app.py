"""Aplicación web simple de xestión de tarefas feita con Flask e SQLite."""
import sqlite3
from pathlib import Path

from flask import Flask, abort, flash, g, redirect, render_template, request, url_for

BASE_DIR = Path(__file__).resolve().parent
DATABASE = BASE_DIR / "tarefas.db"

app = Flask(__name__)
app.config["SECRET_KEY"] = "cambiar-en-produccion"


# --- Base de datos -----------------------------------------------------------

def get_db():
    """Devolve unha conexión á base de datos (unha por petición)."""
    if "db" not in g:
        g.db = sqlite3.connect(DATABASE)
        g.db.row_factory = sqlite3.Row
    return g.db


@app.teardown_appcontext
def close_db(exception=None):
    db = g.pop("db", None)
    if db is not None:
        db.close()


def init_db():
    """Crea a táboa de tarefas se non existe."""
    with sqlite3.connect(DATABASE) as db:
        db.execute(
            """
            CREATE TABLE IF NOT EXISTS tarefas (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                titulo TEXT NOT NULL,
                descricion TEXT,
                feita INTEGER NOT NULL DEFAULT 0,
                creada TIMESTAMP DEFAULT CURRENT_TIMESTAMP
            )
            """
        )


def get_tarefa(id):
    tarefa = get_db().execute("SELECT * FROM tarefas WHERE id = ?", (id,)).fetchone()
    if tarefa is None:
        abort(404)
    return tarefa


# --- Rutas -------------------------------------------------------------------

@app.route("/")
def index():
    filtro = request.args.get("filtro", "todas")
    consulta = "SELECT * FROM tarefas"
    if filtro == "pendentes":
        consulta += " WHERE feita = 0"
    elif filtro == "feitas":
        consulta += " WHERE feita = 1"
    consulta += " ORDER BY feita, creada DESC"
    tarefas = get_db().execute(consulta).fetchall()
    return render_template("index.html", tarefas=tarefas, filtro=filtro)


@app.route("/nova", methods=["GET", "POST"])
def nova():
    if request.method == "POST":
        titulo = request.form.get("titulo", "").strip()
        descricion = request.form.get("descricion", "").strip()
        if not titulo:
            flash("O título é obrigatorio.", "erro")
            return render_template("formulario.html", tarefa=request.form)
        db = get_db()
        db.execute(
            "INSERT INTO tarefas (titulo, descricion) VALUES (?, ?)",
            (titulo, descricion),
        )
        db.commit()
        flash("Tarefa creada.", "ok")
        return redirect(url_for("index"))
    return render_template("formulario.html", tarefa=None)


@app.route("/<int:id>/editar", methods=["GET", "POST"])
def editar(id):
    tarefa = get_tarefa(id)
    if request.method == "POST":
        titulo = request.form.get("titulo", "").strip()
        descricion = request.form.get("descricion", "").strip()
        if not titulo:
            flash("O título é obrigatorio.", "erro")
            return render_template("formulario.html", tarefa=tarefa)
        db = get_db()
        db.execute(
            "UPDATE tarefas SET titulo = ?, descricion = ? WHERE id = ?",
            (titulo, descricion, id),
        )
        db.commit()
        flash("Tarefa actualizada.", "ok")
        return redirect(url_for("index"))
    return render_template("formulario.html", tarefa=tarefa)


@app.route("/<int:id>/cambiar", methods=["POST"])
def cambiar_estado(id):
    get_tarefa(id)
    db = get_db()
    db.execute("UPDATE tarefas SET feita = 1 - feita WHERE id = ?", (id,))
    db.commit()
    return redirect(request.referrer or url_for("index"))


@app.route("/<int:id>/borrar", methods=["POST"])
def borrar(id):
    get_tarefa(id)
    db = get_db()
    db.execute("DELETE FROM tarefas WHERE id = ?", (id,))
    db.commit()
    flash("Tarefa borrada.", "ok")
    return redirect(url_for("index"))


init_db()

if __name__ == "__main__":
    app.run(debug=True)
