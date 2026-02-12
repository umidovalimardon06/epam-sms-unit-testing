import com.epam.training.sms.SmsEncoder;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class SmsEncoderTest {

    @Test
    @DisplayName("Encoding-single-key")
    public void encodingSingleKey() {
        SmsEncoder smsEncoder = new SmsEncoder();
        String encodedSingleKey = smsEncoder.encode("a");
        assertEquals("2",encodedSingleKey);
    }

    @Test
    @DisplayName("Encoding-mapping-double-key")
    public void encodingMappedDoubleKey() {
        SmsEncoder smsEncoder = new SmsEncoder();
        String encodedSingleKey = smsEncoder.encode("b");
        assertEquals("22",encodedSingleKey);
    }


    @Test
    @DisplayName("Encoding-multiple-characters")
    public void encodingMultipleChars() {
        SmsEncoder smsEncoder = new SmsEncoder();
        String encodedSingleKey = smsEncoder.encode("go");
        assertEquals("4666",encodedSingleKey);
    }

    @Test
    @DisplayName("Encoding-multiple-characters-with-space-ignore")
    public void encodingMultipleSpacedChars() {
        SmsEncoder smsEncoder = new SmsEncoder();
        String result = smsEncoder.encode("aa");

        assertEquals("2 2", result);
    }

    @Test
    @DisplayName("Encoding-empty-input")
    public void encodingEmptyInput() {
        SmsEncoder smsEncoder = new SmsEncoder();
        String encoded = smsEncoder.encode("");
        assertEquals("",encoded);
    }

    @Test
    @DisplayName("Encoding-invalid-input")
    public void encodingInvalidInput() {
        SmsEncoder smsEncoder = new SmsEncoder();

        assertThrows(IllegalArgumentException.class, () -> {
            smsEncoder.encode("é");
        });
    }

}
