# Xestor de tarefas (Flask)

Aplicación web simple para xestionar tarefas, feita con **Flask** e **SQLite**.

## Funcionalidades

- Listar tarefas (filtro: todas / pendentes / feitas)
- Crear, editar e borrar tarefas
- Marcar unha tarefa como feita ou pendente

## Estrutura

```
tarefas/
├── app.py              # Aplicación Flask (rutas e acceso á BD)
├── requirements.txt
├── static/estilo.css
└── templates/
    ├── base.html       # Plantilla base
    ├── index.html      # Listado de tarefas
    └── formulario.html # Crear / editar tarefa
```

## Execución

En Ubuntu/Debian pode ser necesario instalar antes `venv` e `pip`:

```bash
sudo apt install python3-venv python3-pip
```

```bash
cd ud02/tarefas
python3 -m venv .venv
source .venv/bin/activate
pip install -r requirements.txt
flask --app app run --debug
```

Abrir <http://127.0.0.1:5000>. A base de datos `tarefas.db` créase automaticamente.
