package com.usac.archivos;

import com.usac.archivos.services.VideoGameService;
import com.usac.archivos.ui.Menu;
import com.usac.archivos.utils.FileChooser;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        String folderPath = FileChooser.selectPath();
        if (folderPath == null) {
            System.out.println("No se seleccionó ninguna carpeta. Saliendo...");
            return;
        }
        VideoGameService service = new VideoGameService(folderPath);
        Menu menu = new Menu(service);
        menu.showMenu();
    }
}
