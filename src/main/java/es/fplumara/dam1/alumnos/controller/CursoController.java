package es.fplumara.dam1.alumnos.controller;

public class CursoController {
    private CursoService service;

    public CursoController(CursoService service){
        this.service = service;
    }

    private void responder(HttpExchange exchange, int codigo, String contenido) throws IOException {

        byte[] bytes = contenido.getBytes(StandardCharsets.UTF_8);

        exchange.sendResponseHeaders(codigo, bytes.length);

        try(OutputStream os = exchange.getResponseBody()){
            os.write(bytes);
        }
    }

    public void listarCursosActivos(HttpExchange exchange) throws IOException {

        if(!"GET".equalsIgnoreCase(exchange.getRequestMethod())){
            responder(exchange,405,"Metodo no permitido");
            return;
        }

        try{

            List<Curso> cursos = service.listarCursosPorEstado(true);

            StringBuilder json = new StringBuilder("[");

            for(int i=0;i<cursos.size();i++){

                Curso c = cursos.get(i);

                json.append("{")
                        .append("\"id\":").append(c.getId()).append(",")
                        .append("\"activo\":").append(c.getActivo()).append(",")
                        .append("\"nombre\":\"").append(c.getNombre()).append("\"")
                        .append("}");

                if(i < cursos.size()-1){
                    json.append(",");
                }
            }

            json.append("]");

            exchange.getResponseHeaders().add("Access-Control-Allow-Origin","*");
            exchange.getResponseHeaders().add("Content-Type","application/json");

            responder(exchange,200,json.toString());

        }catch(SQLException e){
            responder(exchange,500,"Error del servidor");
        }
    }
}
