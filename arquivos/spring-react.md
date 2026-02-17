### Relacionamento entre entidades
- 01 Introdução
- 02 Criando o projeto

### Ddepencias
- Spring Boot DevTools
- Lombok
- Spring Web Web
- Spring Data JPA
- 03 - Estruturando projeto
### Configurar o properties
```
# Configuração do Servidor
server.port=8080

# Configuração do SQLite
spring.datasource.url=jdbc:sqlite:database.db
spring.datasource.driver-class-name=org.sqlite.JDBC

# Configuração do JPA/Hibernate
spring.jpa.database-platform=org.hibernate.community.dialect.SQLiteDialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

# Desabilitar a feature do Hibernate que tenta buscar informações de banco de dados
spring.jpa.properties.hibernate.jdbc.lob.non_contextual_creation=true
```
# Pom xml
```
      <!-- SQLite JDBC Driver -->
        <dependency>
            <groupId>org.xerial</groupId>
            <artifactId>sqlite-jdbc</artifactId>
            <version>3.44.1.0</version>
        </dependency>
        
        <!-- Hibernate SQLite Dialect -->
        <dependency>
            <groupId>org.hibernate.orm</groupId>
            <artifactId>hibernate-community-dialects</artifactId>
        </dependency>

```
- 04 - Criando modelo de Cargo
- 05 - Criando modelo de Colaborador
- 06 - Criando Repositórios
- 07 - Controle de cargo
- 08 - Teste controle de cargo
- 09 - Controle de colaborador
- 10 - Teste controle de colaborador

### OneToMany
- 11 - Relacionamento OneToMany
- 12 - Criando os modelos de postagem e comentarios
- 13 - Implementando o relacionamento OneToMany

- 14 - Criando os repositorios postagem e comentários
- 15 - Criando o controle de comentários
- 16 - Testando o controle de comentários
- 17 - Criando o controle de postagens
- 18 - Testando o controle de postagens

### ManyToMany

### Spring Boot e React 
- 19 - Relacionamento ManyToMany
- 20 - Criando os modelos Aluno e Curso
- 21 - Implementando o relacionamento ManyToMany
- 22 - MappedBY JoinTable e JoinColumn
- 23 - Criando os repositórios Aluno e Curso
- 24 - Testando projeto ManyToMany
- 25 - Considerações Final
