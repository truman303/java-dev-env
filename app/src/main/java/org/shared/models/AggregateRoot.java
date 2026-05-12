package org.shared.models;

public abstract class AggregateRoot<TId> extends Entity<TId> {

    public AggregateRoot(TId id) {
        super(id);
    }

}