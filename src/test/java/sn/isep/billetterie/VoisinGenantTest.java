
package sn.isep.billetterie;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.BeforeEach;

class VoisinGenantTest {

    static List<Integer> prix = new ArrayList<>();
    @BeforeEach
void nettoyerListe() {
    prix.clear();
}

    @Test
    void premierTestAjouteUnPrix() {
        prix.add(200);
        assertThat(prix).hasSize(1);
    }

    @Test
    void deuxiemeTestAjouteUnPrix() {
        prix.add(400);
        assertThat(prix).hasSize(1);
    }
}

