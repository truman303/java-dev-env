package org.shared.models;

import java.util.List;

public interface IHasDomainEvents {

    List<IDomainEvent> getDomainEvents();

    void clearDomainEvents();
}
