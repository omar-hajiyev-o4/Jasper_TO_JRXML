# Jasper to JRXML Converter

This project is a Spring Boot application that converts compiled `.jasper` files back into `.jrxml` source files.

## How to Run

To start the application, run the following command in your terminal while inside the project directory:

```bash
mvn spring-boot:run
```

## How to Use

1.  Open your browser and navigate to:
    `http://localhost:8080/swagger-ui/index.html`
2.  Locate the **Jasper Converter** section.
3.  Use the `POST /api/jasper/convert-to-jrxml` endpoint.
4.  Click **Try it out**, upload your `.jasper` file, and click **Execute**.
5.  Click the **Download file** link to get your `.jrxml` file.
