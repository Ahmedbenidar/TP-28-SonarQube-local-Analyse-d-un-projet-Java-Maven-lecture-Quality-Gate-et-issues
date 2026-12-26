package com.emsi.tp28;

import com.emsi.tp28.service.NoteService;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class NoteServiceTest {

    private final NoteService service = new NoteService();

    @Test
    void moyenneCalculeeSurPlusieursNotes() {
        assertEquals(13.5, service.moyenne(List.of(10.0, 14.0, 16.5)), 0.001);
    }

    @Test
    void moyenneSurListeVide() {
        assertEquals(0.0, service.moyenne(List.of()), 0.001);
        assertEquals(0.0, service.moyenne(null), 0.001);
    }

    @Test
    void admisEtMentions() {
        assertTrue(service.admis(12.0));
        assertEquals("Tres bien", service.mention(17.0));
        assertEquals("Bien", service.mention(15.0));
        assertEquals("Assez bien", service.mention(13.0));
        assertEquals("Passable", service.mention(10.5));
        assertEquals("Echec", service.mention(8.0));
    }

    @Test
    void historiqueConserveLesMoyennes() {
        service.enregistrer(11.0);
        service.enregistrer(15.0);
        assertEquals(2, service.historique().size());
    }
}
