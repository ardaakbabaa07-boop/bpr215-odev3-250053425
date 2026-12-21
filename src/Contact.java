public class Contact {
    private final String name;
    private final String phone;
    private final String city;

    public Contact(String name, String phone, String city) {
        if (name == null || name.trim().isBlank()) throw new IllegalArgumentException("Ad boş olamaz.");
        if (phone == null || phone.length() != 10 || !phone.startsWith("5"))
            throw new IllegalArgumentException("Telefon 5 ile başlayan 10 rakam olmalı.");
        for (int index = 0; index < phone.length(); index++)
            if (phone.charAt(index) < '0' || phone.charAt(index) > '9')
                throw new IllegalArgumentException("Telefon yalnızca rakam içermeli.");
        this.name = name.trim();
        this.phone = phone;
        this.city = city;
    }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getCity() { return city; }
    @Override public boolean equals(Object other) {
        return other instanceof Contact && phone.equals(((Contact) other).phone);
    }
    @Override public int hashCode() { return phone.hashCode(); }
    @Override public String toString() { return name + " - " + phone + " (" + city + ")"; }
}
