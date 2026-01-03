module LibraryManagementSystem {
    requires org.junit.jupiter.api;
    requires org.junit.jupiter.engine;
    requires org.junit.platform.commons;
    requires org.junit.platform.engine;

    opens com.library.management.test to org.junit.platform.commons;
}
