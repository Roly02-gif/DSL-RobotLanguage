/**
 */
package roboML.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.EObjectWithInverseResolvingEList;
import org.eclipse.emf.ecore.util.InternalEList;

import roboML.Bloc;
import roboML.Function;
import roboML.FunctionCall;
import roboML.Parameter;
import roboML.RoboMLPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Function</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link roboML.impl.FunctionImpl#getFuncall <em>Funcall</em>}</li>
 *   <li>{@link roboML.impl.FunctionImpl#getArgs <em>Args</em>}</li>
 *   <li>{@link roboML.impl.FunctionImpl#getBloc <em>Bloc</em>}</li>
 *   <li>{@link roboML.impl.FunctionImpl#getName <em>Name</em>}</li>
 * </ul>
 *
 * @generated
 */
public class FunctionImpl extends StatementImpl implements Function {
	/**
	 * The cached value of the '{@link #getFuncall() <em>Funcall</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFuncall()
	 * @generated
	 * @ordered
	 */
	protected EList<FunctionCall> funcall;

	/**
	 * The cached value of the '{@link #getArgs() <em>Args</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getArgs()
	 * @generated
	 * @ordered
	 */
	protected EList<Parameter> args;

	/**
	 * The cached value of the '{@link #getBloc() <em>Bloc</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBloc()
	 * @generated
	 * @ordered
	 */
	protected Bloc bloc;

	/**
	 * The default value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected static final String NAME_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getName() <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getName()
	 * @generated
	 * @ordered
	 */
	protected String name = NAME_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected FunctionImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return RoboMLPackage.Literals.FUNCTION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<FunctionCall> getFuncall() {
		if (funcall == null) {
			funcall = new EObjectWithInverseResolvingEList<FunctionCall>(FunctionCall.class, this,
					RoboMLPackage.FUNCTION__FUNCALL, RoboMLPackage.FUNCTION_CALL__FUNCTION);
		}
		return funcall;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Parameter> getArgs() {
		if (args == null) {
			args = new EObjectContainmentEList<Parameter>(Parameter.class, this, RoboMLPackage.FUNCTION__ARGS);
		}
		return args;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Bloc getBloc() {
		return bloc;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetBloc(Bloc newBloc, NotificationChain msgs) {
		Bloc oldBloc = bloc;
		bloc = newBloc;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, RoboMLPackage.FUNCTION__BLOC,
					oldBloc, newBloc);
			if (msgs == null)
				msgs = notification;
			else
				msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setBloc(Bloc newBloc) {
		if (newBloc != bloc) {
			NotificationChain msgs = null;
			if (bloc != null)
				msgs = ((InternalEObject) bloc).eInverseRemove(this,
						EOPPOSITE_FEATURE_BASE - RoboMLPackage.FUNCTION__BLOC, null, msgs);
			if (newBloc != null)
				msgs = ((InternalEObject) newBloc).eInverseAdd(this,
						EOPPOSITE_FEATURE_BASE - RoboMLPackage.FUNCTION__BLOC, null, msgs);
			msgs = basicSetBloc(newBloc, msgs);
			if (msgs != null)
				msgs.dispatch();
		} else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, RoboMLPackage.FUNCTION__BLOC, newBloc, newBloc));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getName() {
		return name;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setName(String newName) {
		String oldName = name;
		name = newName;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, RoboMLPackage.FUNCTION__NAME, oldName, name));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public NotificationChain eInverseAdd(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case RoboMLPackage.FUNCTION__FUNCALL:
			return ((InternalEList<InternalEObject>) (InternalEList<?>) getFuncall()).basicAdd(otherEnd, msgs);
		}
		return super.eInverseAdd(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case RoboMLPackage.FUNCTION__FUNCALL:
			return ((InternalEList<?>) getFuncall()).basicRemove(otherEnd, msgs);
		case RoboMLPackage.FUNCTION__ARGS:
			return ((InternalEList<?>) getArgs()).basicRemove(otherEnd, msgs);
		case RoboMLPackage.FUNCTION__BLOC:
			return basicSetBloc(null, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
		case RoboMLPackage.FUNCTION__FUNCALL:
			return getFuncall();
		case RoboMLPackage.FUNCTION__ARGS:
			return getArgs();
		case RoboMLPackage.FUNCTION__BLOC:
			return getBloc();
		case RoboMLPackage.FUNCTION__NAME:
			return getName();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
		case RoboMLPackage.FUNCTION__FUNCALL:
			getFuncall().clear();
			getFuncall().addAll((Collection<? extends FunctionCall>) newValue);
			return;
		case RoboMLPackage.FUNCTION__ARGS:
			getArgs().clear();
			getArgs().addAll((Collection<? extends Parameter>) newValue);
			return;
		case RoboMLPackage.FUNCTION__BLOC:
			setBloc((Bloc) newValue);
			return;
		case RoboMLPackage.FUNCTION__NAME:
			setName((String) newValue);
			return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
		case RoboMLPackage.FUNCTION__FUNCALL:
			getFuncall().clear();
			return;
		case RoboMLPackage.FUNCTION__ARGS:
			getArgs().clear();
			return;
		case RoboMLPackage.FUNCTION__BLOC:
			setBloc((Bloc) null);
			return;
		case RoboMLPackage.FUNCTION__NAME:
			setName(NAME_EDEFAULT);
			return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
		case RoboMLPackage.FUNCTION__FUNCALL:
			return funcall != null && !funcall.isEmpty();
		case RoboMLPackage.FUNCTION__ARGS:
			return args != null && !args.isEmpty();
		case RoboMLPackage.FUNCTION__BLOC:
			return bloc != null;
		case RoboMLPackage.FUNCTION__NAME:
			return NAME_EDEFAULT == null ? name != null : !NAME_EDEFAULT.equals(name);
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy())
			return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (name: ");
		result.append(name);
		result.append(')');
		return result.toString();
	}

} //FunctionImpl
