/**
 */
package roboML;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Distance</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link roboML.Distance#getConstant <em>Constant</em>}</li>
 * </ul>
 *
 * @see roboML.RoboMLPackage#getDistance()
 * @model
 * @generated
 */
public interface Distance extends Expression {
	/**
	 * Returns the value of the '<em><b>Constant</b></em>' containment reference list.
	 * The list contents are of type {@link roboML.Constant}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Constant</em>' containment reference list.
	 * @see roboML.RoboMLPackage#getDistance_Constant()
	 * @model containment="true"
	 * @generated
	 */
	EList<Constant> getConstant();

} // Distance
