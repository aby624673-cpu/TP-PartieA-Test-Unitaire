package sn.isep.billetterie;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.within;

import org.junit.jupiter.api.Test;

public class ConversionTest {

    Conversion conversion = new Conversion();

    @Test
    void zeroFrancDonneZeroEuro() {
        assertThat(conversion.enEuros(0)).isEqualTo(0.0);
    }

    @Test
    void milleFrancsDonneEnviron1Euro52() {
        // isEqualTo(1.5245) ÉCHOUE à cause des doubles
        // On corrige avec isCloseTo
        assertThat(conversion.enEuros(1000)).isCloseTo(1.5245, within(0.0001));
    }

    @Test
    void francs655957DonneMilleEuros() {
        assertThat(conversion.enEuros(655957)).isCloseTo(1000.0, within(0.01));
    }

    @Test
    void montantNegatifEstRefuse() {
        assertThatThrownBy(() -> conversion.enEuros(-100))
            .isInstanceOf(IllegalArgumentException.class);
    }
}