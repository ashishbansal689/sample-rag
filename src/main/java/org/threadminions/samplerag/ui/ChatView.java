package org.threadminions.samplerag.ui;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;
import org.threadminions.samplerag.service.RagService;


@Route("")
public class ChatView extends VerticalLayout {

    private final RagService ragService;

    private final TextArea history =
            new TextArea();

    private final TextField input =
            new TextField();

    public ChatView(RagService ragService) {

        this.ragService = ragService;

        history.setWidthFull();
        history.setHeight("500px");

        Button send = new Button("Send");

        send.addClickListener(
                e -> askQuestion());

        add(history, input, send);
    }

    private void askQuestion() {

        String question = input.getValue();

        String answer =
                ragService.ask(question);

        history.setValue(
                history.getValue()
                        + "\n\nUser: "
                        + question
                        + "\nAssistant: "
                        + answer);

        input.clear();
    }
}