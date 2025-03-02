import java.util.ArrayList;
import java.util.List;

public class ContactService {
    private List<Contact> contacts = new ArrayList<>();

    public void addContact(Contact contact) {
        for (Contact c : contacts) {
            if (c.getContactId().equals(contact.getContactId())) {
                throw new IllegalArgumentException("Contact ID already exists");
            }
        }
        contacts.add(contact);
    }

    public void deleteContact(String contactId) {
        Contact toRemove = null;
        for (Contact contact : contacts) {
            if (contact.getContactId().equals(contactId)) {
                toRemove = contact;
                break;
            }
        }
        if (toRemove == null) {
            throw new IllegalArgumentException("Contact not found");
        }
        contacts.remove(toRemove);
    }

    public void updateContact(String contactId, String firstName, String lastName, String phone, String address) {
        for (Contact contact : contacts) {
            if (contact.getContactId().equals(contactId)) {
                if (firstName != null) contact.setFirstName(firstName);
                if (lastName != null) contact.setLastName(lastName);
                if (phone != null) contact.setPhone(phone);
                if (address != null) contact.setAddress(address);
                return;
            }
        }
        throw new IllegalArgumentException("Contact not found");
    }

    public Contact getContact(String contactId) {
        for (Contact contact : contacts) {
            if (contact.getContactId().equals(contactId)) {
                return contact;
            }
        }
        return null; // or throw an exception
    }
}