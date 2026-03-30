/**
 */
package roboML;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Function</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link roboML.Function#getFuncall <em>Funcall</em>}</li>
 *   <li>{@link roboML.Function#getArgs <em>Args</em>}</li>
 *   <li>{@link roboML.Function#getBloc <em>Bloc</em>}</li>
 *   <li>{@link roboML.Function#getName <em>Name</em>}</li>
 * </ul>
 *
 * @see roboML.RoboMLPackage#getFunction()
 * @model
 * @generated
 */
public interface Function extends Statement {
	/**
	 * Returns the value of the '<em><b>Funcall</b></em>' reference list.
	 * The list contents are of type {@link roboML.FunctionCall}.
	 * It is bidirectional and its opposite is '{@link roboML.FunctionCall#getFunction <em>Function</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Funcall</em>' reference list.
	 * @see roboML.RoboMLPackage#getFunction_Funcall()
	 * @see roboML.FunctionCall#getFunction
	 * @model opposite="function"
	 * @generated
	 */
	EList<FunctionCall> getFuncall();

	/**
	 * Returns the value of the '<em><b>Args</b></em>' containment reference list.
	 * The list contents are of type {@link roboML.Parameter}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Args</em>' containment reference list.
	 * @see roboML.RoboMLPackage#getFunction_Args()
	 * @model containment="true"
	 * @generated
	 */
	EList<Parameter> getArgs();

	/**
	 * Returns the value of the '<em><b>Bloc</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Bloc</em>' containment reference.
	 * @see #setBloc(Bloc)
	 * @see roboML.RoboMLPackage#getFunction_Bloc()
	 * @model containment="true"
	 * @generated
	 */
	Bloc getBloc();

	/**
	 * Sets the value of the '{@link roboML.Function#getBloc <em>Bloc</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Bloc</em>' containment reference.
	 * @see #getBloc()
	 * @generated
	 */
	void setBloc(Bloc value);

	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see roboML.RoboMLPackage#getFunction_Name()
	 * @model
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link roboML.Function#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

} // Function
