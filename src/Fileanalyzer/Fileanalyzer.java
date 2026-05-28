package Fileanalyzer;

import java.io.File;
import java.util.List;
import java.util.Map;

public class Fileanalyzer {
    //recursivo cuando encuentra una carpeta se llama asi mismo
    public static void contarPorExtension(File dir,Map<String,Integer>conteo){
        File[]contenido=dir.listFiles();
        if(contenido==null){
            return;
        }
        for(File archivo:contenido){
            if(archivo.isDirectory()){
                contarPorExtension(archivo,conteo);
            }
            else if(archivo.isFile()){
                clasificarArchivo(archivo,conteo);
            }
        }
    }
    //Determina la categoria y suma en esta
    private static void clasificarArchivo(File archivo,Map<String,Integer>conteo){
        String extension=obtenerExtension(archivo.getName());
        switch(extension.toLowerCase()){
            case "txt":
                conteo.put("txt",conteo.get("txt")+1);
                break;
            case "java":
                conteo.put("java",conteo.get("java")+1);
                break;
            case "pdf":
                conteo.put("pdf",conteo.get("pdf")+1);
                break;
            default:
                conteo.put("otros",conteo.get("otros")+1);
                break;
        }
    }
    private static String obtenerExtension(String nombre){
        int ultimoPunto=nombre.lastIndexOf('.');
        if (ultimoPunto==-1 || ultimoPunto==nombre.length()-1){
            return "";
        }
        return nombre.substring(ultimoPunto+1).toLowerCase();
    }
    //Busca por nombre usando recursividad
    public static void buscarPorNombre(File dir,String textoBusqueda,List<String> resultados){
        File[] contenido=dir.listFiles();
        if(contenido==null){
            return;
        }
        String busquedaLower=textoBusqueda.toLowerCase();
        for(File archivo:contenido){
            if(archivo.isDirectory()){
                buscarPorNombre(archivo,textoBusqueda,resultados);
            } else if(archivo.isFile()){
                if(archivo.getName().toLowerCase().contains(busquedaLower)){
                    resultados.add(archivo.getAbsolutePath());
                }
            }
        }
    }
}
