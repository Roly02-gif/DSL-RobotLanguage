/**
 */
package roboML;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Constant</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link roboML.Constant#getFloatValue <em>Float Value</em>}</li>
 * </ul>
 *
 * @see roboML.RoboMLPackage#getConstant()
 * @model
 * @generated
 */
public interface Constant extends Expression {
	/**
	 * Returns the value of the '<em><b>Float Value</b></em>' attribute list.
	 * The list contents are of type {@link java.lang.Float}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Float Value</em>' attribute list.
	 * @see roboML.RoboMLPackage#getConstant_FloatValue()
	 * @model required="true"
	 * @generated
	 */
	EList<Float> getFloatValue();

} // Constant
