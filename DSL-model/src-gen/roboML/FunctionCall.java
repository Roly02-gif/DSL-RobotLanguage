/**
 */
package roboML;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Function Call</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link roboML.FunctionCall#getActualArgs <em>Actual Args</em>}</li>
 *   <li>{@link roboML.FunctionCall#getFunction <em>Function</em>}</li>
 * </ul>
 *
 * @see roboML.RoboMLPackage#getFunctionCall()
 * @model
 * @generated
 */
public interface FunctionCall extends Expression {
	/**
	 * Returns the value of the '<em><b>Actual Args</b></em>' containment reference list.
	 * The list contents are of type {@link roboML.Expression}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Actual Args</em>' containment reference list.
	 * @see roboML.RoboMLPackage#getFunctionCall_ActualArgs()
	 * @model containment="true"
	 * @generated
	 */
	EList<Expression> getActualArgs();

	/**
	 * Returns the value of the '<em><b>Function</b></em>' reference.
	 * It is bidirectional and its opposite is '{@link roboML.Function#getFuncall <em>Funcall</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Function</em>' reference.
	 * @see #setFunction(Function)
	 * @see roboML.RoboMLPackage#getFunctionCall_Function()
	 * @see roboML.Function#getFuncall
	 * @model opposite="funcall"
	 * @generated
	 */
	Function getFunction();

	/**
	 * Sets the value of the '{@link roboML.FunctionCall#getFunction <em>Function</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Function</em>' reference.
	 * @see #getFunction()
	 * @generated
	 */
	void setFunction(Function value);

} // FunctionCall
