package triunityhr;

import java.io.IOException;

import triunityhr.view.Panel;

/**
 *
 * @author Jesus GIl
 * @author Jose Matias
 * @author Luis Martin
 */
public class TriUnityHR {

    public static void main(String[] args) throws IOException {
        Panel panel = new Panel();
        panel.cargarFXML();
    }
}
