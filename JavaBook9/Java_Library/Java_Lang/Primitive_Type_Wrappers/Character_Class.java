import java.lang.Character;

public class Character_Class{
  
  public void constants(){
    System.out.println("MIN_VALUE: "+Character.MIN_VALUE);
    System.out.println("MAX_VALUE: "+Character.MAX_VALUE);
    System.out.println("MIN_RADIX: "+Character.MIN_RADIX);
    System.out.println("MAX_RADIX: "+Character.MAX_RADIX);
    System.out.println("TYPE: "+Character.TYPE);
    System.out.println("SIZE: "+Character.SIZE);
    System.out.println("BYTES: "+Character.BYTES);
    System.out.println("\nUnicode Character Constant");
    System.out.println("UNASSIGNED: "+Character.UNASSIGNED);
    System.out.println("UPPERCASE_LETTER: "+Character.UPPERCASE_LETTER);
    System.out.println("LOWERCASE_LETTER: "+Character.LOWERCASE_LETTER);
    System.out.println("TITLECASE_LETTER: "+Character.TITLECASE_LETTER);
    System.out.println("MODIFIER_LETTER: "+Character.MODIFIER_LETTER);
    System.out.println("OTHER_LETTER: "+Character.OTHER_LETTER);
    System.out.println("NON_SPACING_MARK: "+Character.NON_SPACING_MARK);
    System.out.println("ENCLOSING_MARK: "+Character.ENCLOSING_MARK);
    System.out.println("COMBINING_SPACING_MARK: "+Character.COMBINING_SPACING_MARK);
    System.out.println("DECIMAL_DIGIT_NUMBER: "+Character.DECIMAL_DIGIT_NUMBER);
    System.out.println("LETTER_NUMBER: "+Character.LETTER_NUMBER);
    System.out.println("OTHER_NUMBER: "+Character.OTHER_NUMBER);
    System.out.println("SPACE_SEPARATOR: "+Character.SPACE_SEPARATOR);
    System.out.println("LINE_SEPARATOR: "+Character.LINE_SEPARATOR);
    System.out.println("PARAGRAPH_SEPARATOR: "+Character.PARAGRAPH_SEPARATOR);
    System.out.println("CONTROL: "+Character.CONTROL);
    System.out.println("FORMAT: "+Character.FORMAT);
    System.out.println("PRIVATE_USE: "+Character.PRIVATE_USE);
    System.out.println("SURROGATE: "+Character.SURROGATE);
    System.out.println("DASH_PUNCTUATION: "+Character.DASH_PUNCTUATION);
    System.out.println("START_PUNCTUATION: "+Character.START_PUNCTUATION);
    System.out.println("END_PUNCTUATION: "+Character.END_PUNCTUATION);
    System.out.println("CONNECTOR_PUNCTUATION: "+Character.CONNECTOR_PUNCTUATION);
    System.out.println("OTHER_PUNCTUATION: "+Character.OTHER_PUNCTUATION);
    System.out.println("MATH_SYMBOL: "+Character.MATH_SYMBOL);
    System.out.println("CURRENCY_SYMBOL: "+Character.CURRENCY_SYMBOL);
    System.out.println("MODIFIER_SYMBOL: "+Character.MODIFIER_SYMBOL);
    System.out.println("OTHER_SYMBOL: "+Character.OTHER_SYMBOL);
    System.out.println("INITIAL_QUOTE_PUNCTUATION: "+Character.INITIAL_QUOTE_PUNCTUATION);
    System.out.println("FINAL_QUOTE_PUNCTUATION: "+Character.FINAL_QUOTE_PUNCTUATION);
    System.out.println("\nDirectionality Constants");
    System.out.println("DIRECTIONALITY_UNDEFINED: "+Character.DIRECTIONALITY_UNDEFINED);
    System.out.println("DIRECTIONALITY_LEFT_TO_RIGHT: "+Character.DIRECTIONALITY_LEFT_TO_RIGHT);
    System.out.println("DIRECTIONALITY_RIGHT_TO_LEFT: "+Character.DIRECTIONALITY_RIGHT_TO_LEFT);
    System.out.println("DIRECTIONALITY_RIGHT_TO_LEFT_ARABIC: "+Character.DIRECTIONALITY_RIGHT_TO_LEFT_ARABIC);
    System.out.println("DIRECTIONALITY_EUROPEAN_NUMBER: "+Character.DIRECTIONALITY_EUROPEAN_NUMBER);
    System.out.println("DIRECTIONALITY_EUROPEAN_NUMBER_SEPARATOR: "+Character.DIRECTIONALITY_EUROPEAN_NUMBER_SEPARATOR);
    System.out.println("DIRECTIONALITY_EUROPEAN_NUMBER_TERMINATOR: "+Character.DIRECTIONALITY_EUROPEAN_NUMBER_TERMINATOR);
    System.out.println("DIRECTIONALITY_ARABIC_NUMBER: "+Character.DIRECTIONALITY_ARABIC_NUMBER);
    System.out.println("DIRECTIONALITY_COMMON_NUMBER_SEPARATOR: "+Character.DIRECTIONALITY_COMMON_NUMBER_SEPARATOR);
    System.out.println("DIRECTIONALITY_NONSPACING_MARK: "+Character.DIRECTIONALITY_NONSPACING_MARK);
    System.out.println("DIRECTIONALITY_BOUNDARY_NEUTRAL: "+Character.DIRECTIONALITY_BOUNDARY_NEUTRAL);
    System.out.println("DIRECTIONALITY_PARAGRAPH_SEPARATOR: "+Character.DIRECTIONALITY_PARAGRAPH_SEPARATOR);
    System.out.println("DIRECTIONALITY_SEGMENT_SEPARATOR: "+Character.DIRECTIONALITY_SEGMENT_SEPARATOR);
    System.out.println("DIRECTIONALITY_WHITESPACE: "+Character.DIRECTIONALITY_WHITESPACE);
    System.out.println("DIRECTIONALITY_OTHER_NEUTRALS: "+Character.DIRECTIONALITY_OTHER_NEUTRALS);
    System.out.println("DIRECTIONALITY_LEFT_TO_RIGHT_EMBEDDING: "+Character.DIRECTIONALITY_LEFT_TO_RIGHT_EMBEDDING);
    System.out.println("DIRECTIONALITY_LEFT_TO_RIGHT_OVERRIDE: "+Character.DIRECTIONALITY_LEFT_TO_RIGHT_OVERRIDE);
    System.out.println("DIRECTIONALITY_RIGHT_TO_LEFT_EMBEDDING: "+Character.DIRECTIONALITY_RIGHT_TO_LEFT_EMBEDDING);
    System.out.println("DIRECTIONALITY_RIGHT_TO_LEFT_OVERRIDE: "+Character.DIRECTIONALITY_RIGHT_TO_LEFT_OVERRIDE);
    System.out.println("DIRECTIONALITY_POP_DIRECTIONAL_FORMAT: "+Character.DIRECTIONALITY_POP_DIRECTIONAL_FORMAT);
    System.out.println("DIRECTIONALITY_LEFT_TO_RIGHT_ISOLATE: "+Character.DIRECTIONALITY_LEFT_TO_RIGHT_ISOLATE);
    System.out.println("DIRECTIONALITY_RIGHT_TO_LEFT_ISOLATE: "+Character.DIRECTIONALITY_RIGHT_TO_LEFT_ISOLATE);
    System.out.println("DIRECTIONALITY_FIRST_STRONG_ISOLATE: "+Character.DIRECTIONALITY_FIRST_STRONG_ISOLATE);
    System.out.println("DIRECTIONALITY_POP_DIRECTIONAL_ISOLATE: "+Character.DIRECTIONALITY_POP_DIRECTIONAL_ISOLATE);
  }

  public void general_character(){
    System.out.println("\nGeneral Character");
    System.out.println("isLowerCase: "+Character.isLowerCase('A'));
    System.out.println("isLowerCase: "+Character.isLowerCase('a'));
    //
    System.out.println("isUpperCase: "+Character.isUpperCase('A'));
    System.out.println("isUpperCase: "+Character.isUpperCase('a'));
    //
    System.out.println("isTitleCase: "+Character.isTitleCase('A'));
    System.out.println("isTitleCase: "+Character.isTitleCase('a'));
    //
    System.out.println("isDigit: "+Character.isDigit('A'));
    System.out.println("isDigit: "+Character.isDigit('1'));
    //
    System.out.println("isDefined: "+Character.isDefined('A'));
    System.out.println("isDefined: "+Character.isDefined('0'));
    //
    System.out.println("isLetter: "+Character.isLetter('A'));
    System.out.println("isLetter: "+Character.isLetter('1'));
    //
    System.out.println("isLetterOrDigit: "+Character.isLetterOrDigit('A'));
    System.out.println("isLetterOrDigit: "+Character.isLetterOrDigit('1'));
    //
    System.out.println("toLowerCase: "+Character.toLowerCase('A'));
    //
    System.out.println("toUpperCase: "+Character.toUpperCase('a'));
    //
    System.out.println("toTitleCase: "+Character.toTitleCase('a'));
    System.out.println("toTitleCase: "+Character.toTitleCase('A'));
    //
    System.out.println("digit: "+Character.digit('1', 2));
    System.out.println("digit: "+Character.digit('7', 8));
    System.out.println("digit: "+Character.digit('9', 10));
    System.out.println("digit: "+Character.digit('F', 16));
    //
    System.out.println("getNumericValue: "+Character.getNumericValue('A'));
    System.out.println("getNumericValue: "+Character.getNumericValue('a'));
    System.out.println("getNumericValue: "+Character.getNumericValue('1'));
    System.out.println("getNumericValue: "+Character.getNumericValue('Z'));
    System.out.println("getNumericValue: "+Character.getNumericValue('z'));
    //
    System.out.println("isSpaceChar: "+Character.isSpaceChar(' '));
    System.out.println("isSpaceChar: "+Character.isSpaceChar('A'));
    //
    System.out.println("isWhitespace: "+Character.isWhitespace(' '));
    System.out.println("isWhitespace: "+Character.isWhitespace('A'));
    //
    System.out.println("getDirectionality: "+Character.getDirectionality('A'));
    System.out.println("getDirectionality: "+Character.getDirectionality('a'));
    //
    System.out.println("isMirrored: "+Character.isMirrored('A'));
    System.out.println("isMirrored: "+Character.isMirrored('a'));
    //
    System.out.println("hashCode: "+Character.hashCode('A'));
    System.out.println("hashCode: "+Character.hashCode('a'));
  }

  public void surrogate_codePoint(){
    System.out.println("\nSurrogate_CodePoint");
    System.out.println("charCount: "+Character.charCount(0x0000));
    System.out.println("charCount: "+Character.charCount(0xFFFF));
    System.out.println("charCount: "+Character.charCount(0x10FFFF));
    //
    char ar1[] = Character.toChars(0x0000);
    System.out.println("Length of ar1: "+ar1.length);
    System.out.println("Elements in ar1: ");
    for(char i: ar1){
      System.out.println(i);
    }
    char ar2[] = Character.toChars(0xFFFF);
    System.out.println("Length of ar2: "+ar2.length);
    System.out.println("Elements in ar2: ");
    for(char i: ar2){
      System.out.println(i);
    }
    char ar3[] = Character.toChars(0x10FFFF);
    System.out.println("Length of ar3: "+ar3.length);
    System.out.println("Elements in ar3: ");
    for(char i: ar3){
      System.out.println(i);
    }
    //
    char ar4[] = {'A', 'B', 'C', 'D', 'E'};
    Character.toChars(0x0000, ar4, 0);
    System.out.println("Length of ar4: "+ar4.length);
    System.out.println("Elements in ar4: ");
    for(char i: ar4){
      System.out.println(i);
    }
    Character.toChars(0xFFFF, ar4, 0);
    System.out.println("Length of ar4: "+ar4.length);
    System.out.println("Elements in ar4: ");
    for(char i: ar4){
      System.out.println(i);
    }
    Character.toChars(0x10FFFF, ar4, 0);
    System.out.println("Length of ar4: "+ar4.length);
    System.out.println("Elements in ar4: ");
    for(char i: ar4){
      System.out.println(i);
    }
    //
    char ar5[] = Character.toChars(0x1F600);
    System.out.println("High surrogate: "+ar5[0]);
    System.out.println("Low surrogate: "+ar5[1]);
    int codePoint = Character.toCodePoint(ar5[0], ar5[1]);
    System.out.println("Code point: "+codePoint);
    System.out.println("In Hex: "+Integer.toHexString(codePoint).toUpperCase());
    //
    char ch = '\uD800';
    System.out.println("Is high surrogate: "+Character.isHighSurrogate(ch));
    ch = '\uDBFF';
    System.out.println("Is high surrogate: "+Character.isHighSurrogate(ch));
    ch = '\uDC00';
    System.out.println("Is high surrogate: "+Character.isHighSurrogate(ch));
    ch = '\uDFFF';
    System.out.println("Is high surrogate: "+Character.isHighSurrogate(ch));
    //
    ch = '\uDC00';
    System.out.println("Is low surrogate: "+Character.isLowSurrogate(ch));
    ch = '\uDFFF';
    System.out.println("Is low surrogate: "+Character.isLowSurrogate(ch));
    ch = '\uD800';
    System.out.println("Is low surrogate: "+Character.isLowSurrogate(ch));
    ch = '\uDBFF';
    System.out.println("Is low surrogate: "+Character.isLowSurrogate(ch));
    //
    System.out.println("Is Surrogate: "+Character.isSurrogate('\uD800'));
    System.out.println("Is Surrogate: "+Character.isSurrogate('\uDBFF'));
    System.out.println("Is Surrogate: "+Character.isSurrogate('\uDC00'));
    System.out.println("Is Surrogate: "+Character.isSurrogate('\uDFFF'));
    System.out.println("Is Surrogate: "+Character.isSurrogate('\u0000'));
    System.out.println("Is Surrogate: "+Character.isSurrogate('\uFFFF'));
    //
    char ch1 = '\uD800';
    char ch2 = '\uDC00';
    System.out.println("Is surrogate pair: "+Character.isSurrogatePair(ch1, ch2));
    System.out.println("Is surrogate pair: "+Character.isSurrogatePair(ch2, ch1));
    ch1 = '\uDBFF';
    ch2 = '\uDFFF';
    System.out.println("Is surrogate pair: "+Character.isSurrogatePair(ch1, ch2));
    System.out.println("Is surrogate pair: "+Character.isSurrogatePair(ch2, ch1));
    int ucp = 0;
    System.out.println("Is valid code point: "+Character.isValidCodePoint(ucp));
    ucp = 1_114_111;
    System.out.println("Is valid code point: "+Character.isValidCodePoint(ucp));
    int bmpcp = 0;
    System.out.println("Is valid BMP code point: "+Character.isBmpCodePoint(bmpcp));
    bmpcp = 65_535;
    System.out.println("Is valid BMP code point: "+Character.isBmpCodePoint(bmpcp));
    bmpcp = 1_114_111;
    System.out.println("Is valid BMP code point: "+Character.isBmpCodePoint(bmpcp));
    int suppcp = 65_535;
    System.out.println("Is valid supplementary code point: "+Character.isSupplementaryCodePoint(suppcp));
    suppcp = 65_536;
    System.out.println("Is valid supplementary code point: "+Character.isSupplementaryCodePoint(suppcp));
    suppcp = 1_114_111;
    System.out.println("Is valid supplementary code point: "+Character.isSupplementaryCodePoint(suppcp));
    //
    String st = "A😀B";
    for(int i=0;i<st.length();i++){
      System.out.println("Code point at "+i+": "+Character.codePointAt(st, i));
    }
    StringBuffer sb = new StringBuffer("A😀B");
    for(int i=0;i<sb.length();i++){
      System.out.println("Code point at "+i+": "+Character.codePointAt(sb, i));
    }
    StringBuilder sbb = new StringBuilder("A😀B");
    for(int i=0;i<sbb.length();i++){
      System.out.println("Code point at "+i+": "+Character.codePointAt(sbb, i));
    }
    char ar6[] = {'A', 'B'};
    for(int i=0;i<ar6.length;i++){
      System.out.println("Code point at "+i+": "+Character.codePointAt(ar6, i));
    }
    //
    st = "A😀B";
    for(int i=1;i<=st.length();i++){
      System.out.println("Code point before "+i+": "+Character.codePointBefore(st, i));
    }
    sb = new StringBuffer("A😀B");
    for(int i=1;i<=sb.length();i++){
      System.out.println("Code point before "+i+": "+Character.codePointBefore(sb, i));
    }
    sbb = new StringBuilder("A😀B");
    for(int i=1;i<=sbb.length();i++){
      System.out.println("Code point before "+i+": "+Character.codePointBefore(sbb, i));
    }
    for(int i=1;i<=ar6.length;i++){
      System.out.println("Code point before "+i+": "+Character.codePointBefore(ar6, i));
    }
    //
    st = "A😀B";
    System.out.println("Code Point Count: "+Character.codePointCount(st, 0, st.length()));
    sb = new StringBuffer("A😀B");
    System.out.println("Code Point Count: "+Character.codePointCount(sb, 0, st.length()));
    sbb = new StringBuilder("A😀B");
    System.out.println("Code Point Count: "+Character.codePointCount(sbb, 0, st.length()));
    char ar7[] = {'A', 'B'};
    System.out.println("Code Point Count: "+Character.codePointCount(ar7, 0, ar7.length));
    //
    st = "A😀B";
    int off_ind = Character.offsetByCodePoints(st, 0, 2);
    System.out.println("By offset code points: "+off_ind);
    System.out.println("character at offset code points: "+st.charAt(off_ind));
    char ar8[] = {'A', 'B', 'C'};
    off_ind = Character.offsetByCodePoints(ar8, 0, ar8.length, 0, 2);
    System.out.println("By offset code points: "+off_ind);
    System.out.println("character at offset code points: "+ar8[off_ind]);
  }

  public static void main(String[] args){
    Character_Class ob = new Character_Class();
    ob.constants();
    ob.general_character();
    ob.surrogate_codePoint();
  }
}