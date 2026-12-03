# Xestor de tarefas (Flask)

Aplicación web simple para xestionar tarefas, feita con **Flask** e **SQLite**.

## Funcionalidades

- Listar tarefas (filtro: todas / pendentes / feitas)
- Crear, editar e borrar tarefas
- Marcar unha tarefa como feita ou pendente

## Documentación

### Requisitos funcionais

| ID    | Requisito |
|-------|-----------|
| RF-01 | O sistema debe mostrar o listado de todas as tarefas, ordenadas primeiro as pendentes e despois por data de creación (máis recentes primeiro). |
| RF-02 | O sistema debe permitir filtrar o listado por estado: *todas*, *pendentes* ou *feitas*. |
| RF-03 | O usuario debe poder crear unha tarefa indicando un título (obrigatorio) e unha descrición (opcional). |
| RF-04 | O sistema debe rexeitar a creación ou edición dunha tarefa sen título e amosar unha mensaxe de erro. |
| RF-05 | O sistema debe gardar automaticamente a data e hora de creación de cada tarefa. |
| RF-06 | O usuario debe poder editar o título e a descrición dunha tarefa existente. |
| RF-07 | O usuario debe poder marcar unha tarefa como feita ou volver marcala como pendente. |
| RF-08 | O usuario debe poder borrar unha tarefa, previa confirmación. |
| RF-09 | O sistema debe amosar mensaxes informativas tras crear, actualizar ou borrar unha tarefa. |
| RF-10 | O sistema debe devolver un erro 404 se se intenta acceder a unha tarefa que non existe. |

### Requisitos non funcionais

| ID     | Tipo            | Requisito |
|--------|-----------------|-----------|
| RNF-01 | Tecnoloxía      | A aplicación desenvólvese en Python 3 co framework Flask (≥ 3.0) e plantillas Jinja2. |
| RNF-02 | Persistencia    | Os datos almacénanse nunha base de datos SQLite (`tarefas.db`) que se crea automaticamente no primeiro arranque. |
| RNF-03 | Usabilidade     | A interface debe estar en galego e ser sinxela: todas as operacións accesibles desde, como máximo, dous clics desde a páxina principal. |
| RNF-04 | Seguridade      | As consultas SQL deben ser parametrizadas para evitar inxección SQL. |
| RNF-05 | Seguridade      | As operacións que modifican datos (cambiar estado, borrar) só se aceptan mediante peticións `POST`. |
| RNF-06 | Seguridade      | A clave secreta (`SECRET_KEY`) debe cambiarse antes de despregar en produción. |
| RNF-07 | Compatibilidade | A aplicación debe funcionar nos navegadores modernos (Firefox, Chrome, Edge) sen necesidade de JavaScript adicional. |
| RNF-08 | Rendemento      | Cada petición debe resolverse nun tempo inferior a 1 segundo cun volume de ata 1000 tarefas. |
| RNF-09 | Mantemento      | O código organízase separando a lóxica (`app.py`), as vistas (`templates/`) e os estilos (`static/`). |
| RNF-10 | Portabilidade   | A instalación debe poder facerse nun contorno virtual (`venv`) só con `pip install -r requirements.txt`. |

### Casos de uso

#### Diagrama de casos de uso

```mermaid
flowchart LR
    U(("👤<br/>Usuario"))

    subgraph S["Xestor de tarefas"]
        CU1(["CU-01 Listar tarefas"])
        CU2(["CU-02 Filtrar tarefas"])
        CU3(["CU-03 Crear tarefa"])
        CU4(["CU-04 Editar tarefa"])
        CU5(["CU-05 Cambiar estado"])
        CU6(["CU-06 Borrar tarefa"])
        CUV(["Validar título"])
    end

    U --- CU1
    U --- CU3
    U --- CU4
    U --- CU5
    U --- CU6
    CU2 -. "«extend»" .-> CU1
    CU3 -. "«include»" .-> CUV
    CU4 -. "«include»" .-> CUV
```

#### Descrición dos casos de uso

**CU-01 Listar tarefas**

| | |
|---|---|
| **Actor** | Usuario |
| **Descrición** | O usuario consulta as tarefas existentes. |
| **Precondicións** | Ningunha. |
| **Fluxo principal** | 1. O usuario accede á páxina principal.<br>2. O sistema amosa as tarefas (pendentes primeiro, despois as feitas; as máis recentes primeiro). |
| **Fluxo alternativo** | 2a. Non hai tarefas: o sistema amosa "Non hai tarefas". |
| **Postcondicións** | Ningunha. |

**CU-02 Filtrar tarefas** (estende CU-01)

| | |
|---|---|
| **Actor** | Usuario |
| **Descrición** | O usuario restrinxe o listado segundo o estado das tarefas. |
| **Precondicións** | O usuario está no listado. |
| **Fluxo principal** | 1. O usuario selecciona un filtro (*Todas*, *Pendentes* ou *Feitas*).<br>2. O sistema amosa só as tarefas que cumpren o filtro e marca o filtro activo. |
| **Postcondicións** | Ningunha. |

**CU-03 Crear tarefa**

| | |
|---|---|
| **Actor** | Usuario |
| **Descrición** | O usuario dá de alta unha nova tarefa. |
| **Precondicións** | Ningunha. |
| **Fluxo principal** | 1. O usuario preme "+ Nova tarefa".<br>2. O sistema amosa o formulario baleiro.<br>3. O usuario introduce título e, opcionalmente, descrición, e preme "Gardar".<br>4. O sistema valida o título (*include* Validar título).<br>5. O sistema garda a tarefa como pendente coa data actual.<br>6. O sistema volve ao listado e amosa "Tarefa creada". |
| **Fluxo alternativo** | 4a. Título baleiro: o sistema amosa "O título é obrigatorio" e volve ao paso 3 conservando os datos.<br>3a. O usuario preme "Cancelar": volve ao listado sen gardar. |
| **Postcondicións** | Existe unha nova tarefa pendente. |

**CU-04 Editar tarefa**

| | |
|---|---|
| **Actor** | Usuario |
| **Descrición** | O usuario modifica o título e/ou a descrición dunha tarefa. |
| **Precondicións** | A tarefa existe. |
| **Fluxo principal** | 1. O usuario preme "Editar" nunha tarefa.<br>2. O sistema amosa o formulario cos datos actuais.<br>3. O usuario modifica os datos e preme "Gardar".<br>4. O sistema valida o título (*include* Validar título).<br>5. O sistema actualiza a tarefa.<br>6. O sistema volve ao listado e amosa "Tarefa actualizada". |
| **Fluxo alternativo** | 1a. A tarefa non existe: o sistema devolve erro 404.<br>4a. Título baleiro: o sistema amosa "O título é obrigatorio" e volve ao paso 3. |
| **Postcondicións** | A tarefa queda cos novos datos. |

**CU-05 Cambiar estado**

| | |
|---|---|
| **Actor** | Usuario |
| **Descrición** | O usuario marca unha tarefa como feita ou como pendente. |
| **Precondicións** | A tarefa existe. |
| **Fluxo principal** | 1. O usuario preme a caixa de verificación da tarefa.<br>2. O sistema inverte o estado (pendente ↔ feita).<br>3. O sistema volve á páxina desde a que se fixo a petición. |
| **Fluxo alternativo** | 1a. A tarefa non existe: o sistema devolve erro 404. |
| **Postcondicións** | O estado da tarefa cambiou. |

**CU-06 Borrar tarefa**

| | |
|---|---|
| **Actor** | Usuario |
| **Descrición** | O usuario elimina unha tarefa. |
| **Precondicións** | A tarefa existe. |
| **Fluxo principal** | 1. O usuario preme "Borrar".<br>2. O sistema pide confirmación.<br>3. O usuario confirma.<br>4. O sistema elimina a tarefa, volve ao listado e amosa "Tarefa borrada". |
| **Fluxo alternativo** | 3a. O usuario cancela: non se borra nada.<br>4a. A tarefa non existe: o sistema devolve erro 404. |
| **Postcondicións** | A tarefa xa non existe. |

### Diagrama de clases

A aplicación non define clases propias (usa funcións de Flask), polo que o diagrama representa o **modelo conceptual** e a responsabilidade de cada compoñente.

```mermaid
classDiagram
    direction LR

    class Tarefa {
        -int id
        -str titulo
        -str descricion
        -bool feita
        -datetime creada
        +cambiarEstado() void
    }

    class Filtro {
        <<enumeration>>
        TODAS
        PENDENTES
        FEITAS
    }

    class XestorTarefas {
        +listar(filtro: Filtro) List~Tarefa~
        +obter(id: int) Tarefa
        +crear(titulo: str, descricion: str) Tarefa
        +editar(id: int, titulo: str, descricion: str) void
        +cambiarEstado(id: int) void
        +borrar(id: int) void
        -validarTitulo(titulo: str) bool
    }

    class BaseDatos {
        -Path ruta
        +conectar() Connection
        +pechar() void
        +inicializar() void
    }

    XestorTarefas "1" o-- "0..*" Tarefa : xestiona
    XestorTarefas ..> Filtro : usa
    XestorTarefas --> "1" BaseDatos : persiste en
```

| Clase | Correspondencia en `app.py` |
|-------|-----------------------------|
| `Tarefa` | Cada fila da táboa `tarefas` (`sqlite3.Row`). |
| `Filtro` | Parámetro `filtro` da URL (`todas`, `pendentes`, `feitas`). |
| `XestorTarefas` | Rutas `index`, `nova`, `editar`, `cambiar_estado`, `borrar` e `get_tarefa`. |
| `BaseDatos` | Funcións `get_db`, `close_db` e `init_db`. |

### Modelo relacional

```mermaid
erDiagram
    TAREFAS {
        INTEGER id PK "AUTOINCREMENT"
        TEXT titulo "NOT NULL"
        TEXT descricion "NULL"
        INTEGER feita "NOT NULL DEFAULT 0 (0 = pendente, 1 = feita)"
        TIMESTAMP creada "DEFAULT CURRENT_TIMESTAMP"
    }
```

Notación textual:

> **TAREFAS** (<u>id</u>, titulo, descricion, feita, creada)

| Atributo | Tipo | Restricións | Descrición |
|----------|------|-------------|------------|
| `id` | INTEGER | PK, AUTOINCREMENT | Identificador único da tarefa. |
| `titulo` | TEXT | NOT NULL | Título da tarefa (máx. 100 caracteres no formulario). |
| `descricion` | TEXT | — | Descrición opcional. |
| `feita` | INTEGER | NOT NULL, DEFAULT 0 | Estado: `0` pendente, `1` feita. |
| `creada` | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Data e hora de creación. |

```sql
CREATE TABLE IF NOT EXISTS tarefas (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    titulo TEXT NOT NULL,
    descricion TEXT,
    feita INTEGER NOT NULL DEFAULT 0,
    creada TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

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
