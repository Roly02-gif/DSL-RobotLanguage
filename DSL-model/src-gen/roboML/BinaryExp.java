/**
 */
package roboML;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Binary Exp</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link roboML.BinaryExp#getLhs <em>Lhs</em>}</li>
 *   <li>{@link roboML.BinaryExp#getRhs <em>Rhs</em>}</li>
 * </ul>
 *
 * @see roboML.RoboMLPackage#getBinaryExp()
 * @model
 * @generated
 */
public interface BinaryExp extends Expression {
	/**
	 * Returns the value of the '<em><b>Lhs</b></em>' containment reference list.
	 * The list contents are of type {@link roboML.Expression}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Lhs</em>' containment reference list.
	 * @see roboML.RoboMLPackage#getBinaryExp_Lhs()
	 * @model containment="true"
	 * @generated
	 */
	EList<Expression> getLhs();

	/**
	 * Returns the value of the '<em><b>Rhs</b></em>' containment reference list.
	 * The list contents are of type {@link roboML.Expression}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Rhs</em>' containment reference list.
	 * @see roboML.RoboMLPackage#getBinaryExp_Rhs()
	 * @model containment="true"
	 * @generated
	 */
	EList<Expression> getRhs();

} // BinaryExp
