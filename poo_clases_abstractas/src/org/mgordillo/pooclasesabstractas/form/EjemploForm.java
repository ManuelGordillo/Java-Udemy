package org.mgordillo.pooclasesabstractas.form;


import org.mgordillo.pooclasesabstractas.form.elementos.ElementoForm;
import org.mgordillo.pooclasesabstractas.form.elementos.InputForm;
import org.mgordillo.pooclasesabstractas.form.elementos.SelectForm;
import org.mgordillo.pooclasesabstractas.form.elementos.TextAreaForm;
import org.mgordillo.pooclasesabstractas.form.elementos.select.Opcion;

import java.util.ArrayList;
import java.util.List;

public class EjemploForm {
    public static void main(String[] args) {

        InputForm username = new InputForm("username");
        InputForm password = new InputForm("clave", "password");
        InputForm email = new InputForm("email","email");
        InputForm edad = new InputForm("edad","number");

        TextAreaForm experiencia = new TextAreaForm("exp",5,9);

        SelectForm lenguaje = new SelectForm("lenguaje");
        Opcion java = new Opcion("1","Java");
        lenguaje.addOpcion(java);
        lenguaje.addOpcion(new Opcion("2", "Python"));
        lenguaje.addOpcion(new Opcion("3", "JavaScript"));
        lenguaje.addOpcion(new Opcion("4", "TypeScript"));
        lenguaje.addOpcion(new Opcion("5", "PHP"));

        username.setValor("john.doe");
        password.setValor("a1b3c3");
        email.setValor("john.doe@gmail.com");
        edad.setValor("28");
        experiencia.setValor("mndsajsgkjga");
        java.setSelected(true);

        List<ElementoForm> elementos = new ArrayList<>();
        elementos.add(username);
        elementos.add(password);
        elementos.add(email);
        elementos.add(edad);
        elementos.add(experiencia);
        elementos.add(lenguaje);

        for (ElementoForm e: elementos){
            System.out.println(e.dibujarHtml());
            System.out.println("</br>");
        }



    }
}
