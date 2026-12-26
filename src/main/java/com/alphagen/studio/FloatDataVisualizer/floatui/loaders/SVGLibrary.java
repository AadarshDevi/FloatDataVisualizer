package com.alphagen.studio.FloatDataVisualizer.floatui.loaders;

import javafx.scene.shape.SVGPath;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilderFactory;
import java.io.InputStream;

public class SVGLibrary {
    public static final String EXIT = "/svg/action/Exit.svg";
    public static final String RELOAD = "/svg/action/Reload.svg";
    public static final String SEND = "/svg/action/Send.svg";
    public static final String DIAL_PAD_MENU = "/svg/icon/Dialpad Menu.svg";

    public static final String MANUAL_BOOK = "/svg/icon/Manual.svg";
    public static final String ABOUT = "/svg/icon/About.svg";
    public static final String DISPLAY = "/svg/icon/Display.svg";

    public static final String CREATE = "/svg/action/Create.svg";
    public static final String EDIT = "/svg/action/Edit.svg";
    public static final String DELETE = "/svg/action/Delete.svg";
    public static final String RENAME = "/svg/action/Rename.svg";
    public static final String SELECT = "/svg/action/Select.svg";
//    public static final String __ = "/svg/.svg";


    public static SVGPath getSVG(String svgFilepath) {
        svgFilepath = GlobalPath.ROOT_PATH + svgFilepath;
        try (InputStream in = SVGLibrary.class.getResourceAsStream(svgFilepath)) {
            if (in == null) throw new Exception("SVG File not found");
            Document document = DocumentBuilderFactory.newInstance()
                    .newDocumentBuilder()
                    .parse(in);
            NodeList paths = document.getElementsByTagName("path");
            if (paths.getLength() == 0) throw new Exception("No path in SVG");
            SVGPath svgPath = new SVGPath();
            svgPath.setContent(((Element) paths.item(0)).getAttribute("d"));
            return svgPath;
        } catch (Exception e) {
            System.out.println("Error loading SVG File: " + svgFilepath);
            e.printStackTrace();
        }
        return null; // todo
    }
}
