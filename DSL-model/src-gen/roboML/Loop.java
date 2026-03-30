/**
 */
package roboML;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Loop</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link roboML.Loop#getIfPart <em>If Part</em>}</li>
 * </ul>
 *
 * @see roboML.RoboMLPackage#getLoop()
 * @model
 * @generated
 */
public interface Loop extends ControlStructure {
	/**
	 * Returns the value of the '<em><b>If Part</b></em>' containment reference list.
	 * The list contents are of type {@link roboML.Bloc}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>If Part</em>' containment reference list.
	 * @see roboML.RoboMLPackage#getLoop_IfPart()
	 * @model containment="true"
	 * @generated
	 */
	EList<Bloc> getIfPart();

} // Loop
