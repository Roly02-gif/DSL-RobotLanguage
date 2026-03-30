/**
 */
package roboML;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Assignation</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link roboML.Assignation#getLeftPart <em>Left Part</em>}</li>
 *   <li>{@link roboML.Assignation#getRightPart <em>Right Part</em>}</li>
 * </ul>
 *
 * @see roboML.RoboMLPackage#getAssignation()
 * @model
 * @generated
 */
public interface Assignation extends Statement {
	/**
	 * Returns the value of the '<em><b>Left Part</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Left Part</em>' containment reference.
	 * @see #setLeftPart(Variable)
	 * @see roboML.RoboMLPackage#getAssignation_LeftPart()
	 * @model containment="true" required="true"
	 * @generated
	 */
	Variable getLeftPart();

	/**
	 * Sets the value of the '{@link roboML.Assignation#getLeftPart <em>Left Part</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Left Part</em>' containment reference.
	 * @see #getLeftPart()
	 * @generated
	 */
	void setLeftPart(Variable value);

	/**
	 * Returns the value of the '<em><b>Right Part</b></em>' containment reference list.
	 * The list contents are of type {@link roboML.Expression}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Right Part</em>' containment reference list.
	 * @see roboML.RoboMLPackage#getAssignation_RightPart()
	 * @model containment="true"
	 * @generated
	 */
	EList<Expression> getRightPart();

} // Assignation
