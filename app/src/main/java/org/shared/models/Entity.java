package org.shared.models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public abstract class Entity<TId> implements IHasDomainEvents {

    private final TId id;
    private final List<IDomainEvent> domainEvents;

    protected Entity(TId id) {
        Objects.requireNonNull(id, "Entity id cannot be null");
        this.id = id;
        domainEvents = new ArrayList<IDomainEvent>();
    }

    public void addDomainEvent(IDomainEvent domainEvent) {
        domainEvents.add(domainEvent);
    }

    public TId getId() {
        return id;
    }

    public List<IDomainEvent> getDomainEvents() {
        return Collections.unmodifiableList(domainEvents);
    }

    public void clearDomainEvents() {
        domainEvents.clear();
    }

    // Override equals and hashCode to compare by id
    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() != this.getClass()) {
            return false;
        }

        Entity<?> other = (Entity<?>) obj;

        // Use Objects.equals to remove linter warning about nullability of TId.
        return Objects.equals(this.id, other.id);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(this.id);
    }

}