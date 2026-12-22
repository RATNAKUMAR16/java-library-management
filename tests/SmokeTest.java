public final class SmokeTest {
    public static void main(String[] args) {
        Catalog catalog = new Catalog(); catalog.add("B1", "Signals");
        assert catalog.setCheckedOut("B1", true).checkedOut();
        assert !catalog.setCheckedOut("B1", false).checkedOut();
        try { catalog.setCheckedOut("missing", true); throw new AssertionError("expected failure"); }
        catch (IllegalArgumentException expected) { }
    }
}
