package br.com.dio.ui.custom.input;

import br.com.dio.model.Space;
import br.com.dio.service.EventEnum;
import br.com.dio.service.EventListener;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;

import static br.com.dio.service.EventEnum.CLEAR_SPACE;

public class NumberText extends JTextField implements EventListener {

    private final Space space;

    public NumberText(Space space) {
        this.space = space;

        var dimension = new Dimension(50, 50);
        this.setSize(dimension);
        this.setPreferredSize(dimension);
        this.setVisible(true);
        this.setFont(new Font("Arial", Font.BOLD, 20));
        this.setHorizontalAlignment(CENTER);
        this.setDocument(new NumbertTextLimit());
        if (space.isFixed()) {
            this.setEditable(false);
            this.setForeground(Color.decode("#1A365D"));
            this.setBackground(Color.WHITE);
        }
        this.getDocument().addDocumentListener(new DocumentListener() {


            @Override
            public void insertUpdate(DocumentEvent e) {
                chanceSpace();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                chanceSpace();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                chanceSpace();
            }

            private void chanceSpace(){
                if(getText().isEmpty()){
                    space.clearSpace();
                    return;
                }

                space.setActual(Integer.parseInt(getText()));
            }

        });

        if(space.isFixed()){
            this.setText(space.getActual().toString());
        }
    }

    @Override
    public void Update(EventEnum eventType) {
        if(eventType.equals(CLEAR_SPACE) && (this.isEditable())){
            this.setText("");
        }
    }
}
