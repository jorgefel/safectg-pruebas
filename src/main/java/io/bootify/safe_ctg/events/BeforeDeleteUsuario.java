package io.bootify.safe_ctg.events;


public class BeforeDeleteUsuario {

    private Long id;

    public BeforeDeleteUsuario(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

}
