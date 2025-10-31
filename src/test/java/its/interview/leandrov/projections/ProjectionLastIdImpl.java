package its.interview.leandrov.projections;

import its.interview.leandrov.repository.projection.ProjectionLastId;

/**
 * Implementation of the ProjectionLastId interface to retrieve the last ID of an entity.
 */
public class ProjectionLastIdImpl implements ProjectionLastId {
  private Integer id;

  public ProjectionLastIdImpl(Integer id) {
    this.id = id;
  }

  @Override
  public Integer getId() {
    return id;
  }
}
