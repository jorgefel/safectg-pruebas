package io.bootify.safe_ctg.events;


public class BeforeDeletePersonaAfectada {

    private Long id;

    public BeforeDeletePersonaAfectada(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

}
