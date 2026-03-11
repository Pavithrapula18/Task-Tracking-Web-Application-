task-tracker/
│
├── backend/                 # Spring Boot application
│   ├── src/main/java        # Java source code
│   ├── src/main/resources   # application.properties, configs
│   ├── Dockerfile
│   └── pom.xml
│
├── frontend/                # React application
│   ├── src
│   ├── public
│   ├── package.json
│   └── Dockerfile
│
├── database/
│   └── schema.sql           # DB scripts if needed
│
├── docker/
│   └── docker-compose.yml   # Run backend, frontend, and PostgreSQL
│
├── docs/                    # Documentation
│   └── project-architecture.md
│
├── README.md                # Project description
└── .gitignore
