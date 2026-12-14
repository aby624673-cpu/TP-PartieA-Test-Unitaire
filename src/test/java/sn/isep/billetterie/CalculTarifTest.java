package sn.isep.billetterie;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class CalculTarifTest {

    private final CalculTarif calcul = new CalculTarif();

    /* 
      @Test
      void un_adulte_en_zone_1_paie_200_francs() {
      // Arrange : le calculateur est prêt (champ ci-dessus)
      // Act
      int prix = calcul.prix(1, 30, false);
      // Assert
      assertThat(prix).isEqualTo(200);
      }
      
      // test pour un adulte de 30 ans en zone 3
      
      @Test
      void un_adulte_de_30_paie_600_franc_en_zone_3() {
      int prix = calcul.prix(3, 30, false);
      assertThat(prix).isEqualTo(600);
      }
      
      // Un test attend 1800 FCFA pour la zone 9 */
      
      
      /*@Test
      void Un_test_attend_1800_FCFA_pour_la_zone_9() {
      int prix = calcul.prix(9, 40, true);
      assertThat(prix).isEqualTo(1800);
      }*/
      
      // un test pour une personne de 70 ans en zone 2
      /* 
      @Test
      void un_test_pour_une_personne_de_70_ans_en_zone_2() {
      int prix = calcul.prix(2, 70, false);
      assertThat(prix).isEqualTo(200);
      }
      
      // un autre pour un étudiant de 60 ans en zone 2
      
      @Test
      void un_autre_pour_un_etudiant_de_60_ans_en_zone_2() {
      int prix = calcul.prix(2, 60, true);
      assertThat(prix).isEqualTo(200);
     }
      
      // etudiant de 20 ans en zone 1 en zone 2 qui paie 4S00 FCFA
      
      @Test
      void etudiant_de_20_ans_en_zone_2_qui_paie_400() {
      int prix = calcul.prix(2, 20, true);
      assertThat(prix).isEqualTo(300);
      }*/
      // TODO chapitre 2 : un test par ligne du tableau des tarifs.
     
      
      /* 
      @Test
      void test2() {
      int x = calcul.prix(3, 70, false);
      int y = calcul.prix(1, 5, false);
      if (y != 0) {
      assertThat(x).isEqualTo(600 / 2);
      assertThat(y).isPositive();
      }
      }
      
      @Test
      void personne_De_70Ans_EnZone3() {
      int x = (calcul.prix(3, 70, false));
      assertThat(x).isEqualTo(300);
      }
      
      @Test
      void enfant_De_5AnsEnZone1() {
      int y = (calcul.prix(1, 5, false));
      // assertThat(y).isPositive();
      assertThat(y).isEqualTo(200);
      }
      @Test
      void enfant_De_4Ans_Ne_Paie_Rien() {
      int prix = (calcul.prix(2, 4, false));
      assertThat(prix).isEqualTo(0);
      }
      
      @Test
      void adulte_De_30Ans_EnZone1_Paie_PleinTarif() {
      int prix = (calcul.prix(1, 30, false));
      assertThat(prix).isEqualTo(200);
      }*/
     
/* 
    @Test
    void age_Negatif_Est_Refuse() {
        assertThatThrownBy(() -> calcul.prix(2, -1, false))
                .isInstanceOf(IllegalArgumentException.class);
    }*/
    /* 
    @Test
    void zone_Inconnue_Est_Refusee() {
        assertThatThrownBy(() -> calcul.prix(9, 20, false))
                .isInstanceOf(IllegalArgumentException.class);
    }*/

        // refus.


    // TODO chapitre 3 : paramétrer les limites (4 et 5 ans, 59 et 60 ans) et les
@ParameterizedTest(name = "zone {0}, {1} ans, etudiant={2} : {3} FCFA")
    @CsvSource({
            "3, 30, false, 600", // si on se trompes de prix plein en zone 3
            "1, 30, false, 200", // si on se trompes de prix plein en zone 1
            "2, 4,  false, 0", // si on oublie le gratuit -5 ans
            "2, 5,  false, 400", // si on mets age <= 5 au lieu de age < 5
            "2, 20, true,  300", // si on oublie la réduction étudiant, c'est la réclamation du voyageur
            "2, 70, false, 200", // si on oublie la réduction senior
            "2, 60, true,  200", // si on cumule 25% + 50% au lieu de prendre la plus forte
            "2, 59, false, 400", // si on met age >= 59 au lieu de age >= 60
            "2, 0, false, 0",
    })
    void prixCalcule(int zone, int age, boolean etudiant, int attendu) {
        assertThat(calcul.prix(zone, age, etudiant)).isEqualTo(attendu);
    }

    @ParameterizedTest(name = "zone {0} refusee")
    @ValueSource(ints = { 0, 4, -1 })
    void zoneInconnueEstRefusee(int zone) {
        assertThatThrownBy(() -> calcul.prix(zone, 20, false))
                .isInstanceOf(IllegalArgumentException.class);
    }
  @Test
void ageNegatifEstRefuseAvecSonMessageExact() {
    assertThatThrownBy(() -> calcul.prix(2, -1, false))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("Age negatif : -1");
}
    }