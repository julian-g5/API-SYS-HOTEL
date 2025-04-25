/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.hotel_las_americas.api.aplicaciones;

import com.hotel_las_americas.api.Entities.Categoria;
import com.hotel_las_americas.api.Entities.Usuario;
import jakarta.persistence.Id;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.text.html.HTMLDocument;
import org.reflections.Reflections;

/**
 *
 * @author julianB
 */
public class Generator {

    public void generarDto(Class<?> clase) {

        String replacer = clase.getSimpleName().replace("com.hotel_las_americas.api.Entities", "");
        Field[] field = clase.getDeclaredFields();
        System.out.println(field.length);
        String plantilla = "";

        Map<String, String> campos = new HashMap<>();
        for (Field f : field) {
            String simpleName = f.getType().getSimpleName();
            String name = f.getName().replace("com.hotel_las_americas.api.Entities", "");

            campos.put(name, simpleName);

        }
        String claseSt
                = "package com.hotel_las_americas.api.Dtos;"
                + "import lombok.Builder;\n"
                + "import lombok.Data;\n"
                + "import lombok.NoArgsConstructor;\n"
                + "import com.hotel_las_americas.api.Entities.Usuario;"
                + "@Data\n"
                + "@Builder\n"
                + "@AllArgsConstructor\n"
                + "@NoArgsConstructor\n"
                + "public class UsuarioDTO {\n".replace("Usuario", replacer);

        String constructo = "public static UsuarioDTO fromEntity(Usuario usuario) {\n"
                + "        return new UsuarioDTO(usuario);\n"
                + "    ";
        StringBuilder claseS = new StringBuilder();
        StringBuilder contructorEn = new StringBuilder();
        contructorEn.append(constructo);
        claseS.append(claseSt);
        System.out.println(campos.size());
        campos.forEach(((clave, valor) -> {
            System.out.println(clave + " " + valor);
            claseS.append("private " + valor + " ").append(clave + " ").append(";\n");
            contructorEn.append("this." + clave + " = " + "usuario.get" + clave + "();");
        }));
        contructorEn.append("}");

        String l = "public UsuarioDTO(Usuario usuario) {\n}";
        claseS.append(l);
        claseS.append(contructorEn).append("\n }");
        String content = claseS.toString().replace("Usuario", replacer).replace("usuario", replacer.toLowerCase());
        File f = new File("C:/Users/julianB/Documents/H_Americas/api_h_americas/src/main/java/com/hotel_las_americas/api/Dtos/" + clase.getSimpleName() + "Dto.java");

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(f))) {
            bw.write(content);
        } catch (IOException ex) {
            Logger.getLogger(Generator.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
/*
    public static void main(String[] args) throws ClassNotFoundException {
        File file = new File("C:/Users/julianB/Documents/H_Americas/api_h_americas/src/main/java/com/hotel_las_americas/api/Entities");
        if (file.exists() && file.isDirectory()) {
            File[] clases = file.listFiles();

            for (File f : clases) {
                String n = "com.hotel_las_americas.api.Entities.";
                if (f.getName().endsWith(".java")) {
                    String name = f.getName().replace(".java", "");

                    Class<?> clase = Class.forName(n + name);
                    new Generator().generarController(clase);
                }

            }
        }

    }*/

    public void generarController(Class<?> clase) {

        String replacer = clase.getSimpleName().replace("com.hotel_las_americas.api.Entities", "");
        Field[] field = clase.getDeclaredFields();
        System.out.println(field.length);
        String plantilla = "";

        Map<String, String> campos = new HashMap<>();
        for (Field f : field) {
            String simpleName = f.getType().getSimpleName();
            String name = f.getName().replace("com.hotel_las_americas.api.Entities", "");

            campos.put(name, simpleName);

        }
        String claseS = "package com.hotel_las_americas.api.controllers;\n" +
"\n" +
"import com.hotel_las_americas.api.Dtos.UsuarioDTO;\n" +
"import com.hotel_las_americas.api.Entities.Usuario;\n" +
"import com.hotel_las_americas.api.services.UsuarioService;\n" +
"import org.springframework.beans.factory.annotation.Autowired;\n" +
"import org.springframework.http.ResponseEntity;\n" +
"import org.springframework.web.bind.annotation.*;\n" +
"\n" +
"import java.util.List;\n" +
"import java.util.Optional;\n" +
"import java.util.UUID;\n" +
"import java.util.logging.Level;\n" +
"import java.util.logging.Logger;\n" +
"\n" +
"@RestController\n" +
"@RequestMapping(\"/usuarios\")\n" +
"public class UsuarioController {\n" +
"\n" +
"    @Autowired\n" +
"    private UsuarioService usuarioService;\n" +
"\n" +
"    @GetMapping\n" +
"    public ResponseEntity<List<Usuario>> listarUsuarios() {\n" +
"        List<Usuario> usuarios = usuarioService.getUsuarios();\n" +
"        return ResponseEntity.ok(usuarios);\n" +
"    }\n" +
"\n" +
"    @GetMapping(\"getById/{id}\")\n" +
"    public ResponseEntity<UsuarioDTO> getById(@PathVariable UUID id) {\n" +
"        Optional<Usuario> usuario = usuarioService.getById(id);\n" +
"        if(usuario.isEmpty()){\n" +
"           return ResponseEntity.notFound().build();\n" +
"        }else{\n" +
"            Usuario user= usuario.get(); \n" +
"            UsuarioDTO nuevoUsuario = UsuarioDTO.fromEntity(user);\n" +
"            return ResponseEntity.ok(nuevoUsuario);\n" +
"        }\n" +
"    }\n" +
"\n" +
"    @PostMapping(\"/save\")\n" +
"    public ResponseEntity<UsuarioDTO> crearUsuario(@RequestBody Usuario usuario) {\n" +
"        UsuarioDTO nuevoUsuario = UsuarioDTO.fromEntity(usuario);\n" +
"        return ResponseEntity.ok(nuevoUsuario);\n" +
"    }\n" +
"\n" +
"    @PutMapping(\"/{id}\")\n" +
"    public ResponseEntity<UsuarioDTO> actualizarUsuario( @RequestBody Usuario usuario) {\n" +
"        Usuario usuarioActualizado;\n" +
"        try {\n" +
"            usuarioActualizado = usuarioService.save( usuario);\n" +
"            UsuarioDTO userDto= UsuarioDTO.fromEntity(usuarioActualizado); \n" +
"            return ResponseEntity.ok(userDto);\n" +
"        } catch (Exception ex) {\n" +
"           return ResponseEntity.badRequest().build();\n" +
"        }\n" +
"            \n" +
"    }\n" +
"\n" +
"    @DeleteMapping(\"/{id}\")\n" +
"    public ResponseEntity<Void> eliminarUsuario(@PathVariable UUID id) {\n" +
"        try {\n" +
"            usuarioService.delete(id);\n" +
"        } catch (Exception ex) {\n" +
"             return ResponseEntity.notFound().build();\n" +
"        }\n" +
"        return ResponseEntity.noContent().build();\n" +
"    }\n" +
"}";

        /* "package com.ejemplo.controlador;\n"
                + "\n"
                + "import com.hotel_las_americas.api.Dtos.UsuarioDto;\n"
                + " rrespe.services.UsuarioService;\n"
                + "import org.springframework.beans.factory.annotation.Autowired;\n"
                + "import org.springframework.http.ResponseEntity;\n"
                + "import org.springframework.web.bind.annotation.*;\n"
                + "\n"
                + "import java.util.List;\n"
                + "\n"
                + "@RestController\n"
                + "@RequestMapping(\"/usuarios\")\n"
                + "public class UsuarioController {\n"
                + "\n"
                + "    @Autowired\n"
                + "    private UsuarioService usuarioService;\n"
                + "\n"
                + "    @GetMapping\n"
                + "    public ResponseEntity<List<UsuarioDto>> getUsuarios() {\n"
                + "        List<UsuarioDto> usuarios = usuarioService.obtenerTodos();\n"
                + "        return ResponseEntity.ok(usuarios);\n"
                + "    }\n"
                + "\n"
                + "    @GetMapping(\"/{id}\")\n"
                + "    public ResponseEntity<UsuarioDto> getById(@PathVariable Long id) {\n"
                + "        UsuarioDto usuario = usuarioService.getById(id);\n"
                + "        return ResponseEntity.ok(usuario);\n"
                + "    }\n"
                + "\n"
                + "    @PostMapping\n"
                + "    public ResponseEntity<UsuarioDto> crearUsuario(@RequestBody UsuarioDto usuarioDto) {\n"
                + "        UsuarioDto nuevoUsuario = usuarioService.fromEntity(usuarioDto);\n"
                + "        return ResponseEntity.ok(nuevoUsuario);\n"
                + "    }\n"
                + "\n"
                + "    @PutMapping(\"/{id}\")\n"
                + "    public ResponseEntity<UsuarioDto> actualizarUsuario(@PathVariable Long id, @RequestBody UsuarioDto usuarioDto) {\n"
                + "        UsuarioDto usuarioActualizado = usuarioService.actualizar(id, usuarioDto);\n"
                + "        return ResponseEntity.ok(usuarioActualizado);\n"
                + "    }\n"
                + "\n"
                + "    @DeleteMapping(\"/{id}\")\n"
                + "    public ResponseEntity<Void> eliminarUsuario(@PathVariable Long id) {\n"
                + "        usuarioService.eliminar(id);\n"
                + "        return ResponseEntity.noContent().build();\n"
                + "    }\n"
                + "}";*/
        String content = claseS.toString().replace("Usuario", replacer).replace("usuario", replacer.toLowerCase()).replace("Long", campos.get("id"));
        File f = new File("C:/Users/julianB/Documents/H_Americas/api_h_americas/src/main/java/com/hotel_las_americas/api/controllers/" + clase.getSimpleName() + "Controller.java");

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(f))) {
            bw.write(content);
        } catch (IOException ex) {
            Logger.getLogger(Generator.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

}
