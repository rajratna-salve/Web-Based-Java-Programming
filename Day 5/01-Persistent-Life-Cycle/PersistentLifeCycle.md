# Hibernate Persistent Life Cycle

## Overview
Hibernate objects pass through different states during their lifecycle.

## States

1. **Transient State**
   - Object is created using the `new` keyword.
   - Not associated with Hibernate Session.
   - Not stored in the database.

2. **Persistent State**
   - Object is associated with an active Hibernate Session.
   - Changes are tracked by Hibernate.
   - Changes can be synchronized with the database.

3. **Detached State**
   - Object was persistent but its Session is closed or the object is detached.
   - Hibernate no longer tracks its changes.

4. **Removed State**
   - Object is marked for deletion using `session.remove()` or `session.delete()` depending on Hibernate version.
   - Database deletion is executed during transaction synchronization.

5. **Re-attached State**
   - A detached object is associated with a new Session again.
   - Can be done using `merge()` or `update()` depending on Hibernate version.

## Practical Objective
To understand and implement different states of an entity object using Hibernate ORM.
