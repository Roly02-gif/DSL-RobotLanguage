/**
 */
package roboML.impl;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

import roboML.Bloc;
import roboML.If;
import roboML.RoboMLPackage;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>If</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link roboML.impl.IfImpl#getBloc <em>Bloc</em>}</li>
 *   <li>{@link roboML.impl.IfImpl#getThenPart <em>Then Part</em>}</li>
 * </ul>
 *
 * @generated
 */
public class IfImpl extends ControlStructureImpl implements If {
	/**
	 * The cached value of the '{@link #getBloc() <em>Bloc</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getBloc()
	 * @generated
	 * @ordered
	 */
	protected EList<Bloc> bloc;

	/**
	 * The cached value of the '{@link #getThenPart() <em>Then Part</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getThenPart()
	 * @generated
	 * @ordered
	 */
	protected EList<Bloc> thenPart;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected IfImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return RoboMLPackage.Literals.IF;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Bloc> getBloc() {
		if (bloc == null) {
			bloc = new EObjectContainmentEList<Bloc>(Bloc.class, this, RoboMLPackage.IF__BLOC);
		}
		return bloc;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Bloc> getThenPart() {
		if (thenPart == null) {
			thenPart = new EObjectContainmentEList<Bloc>(Bloc.class, this, RoboMLPackage.IF__THEN_PART);
		}
		return thenPart;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
		case RoboMLPackage.IF__BLOC:
			return ((InternalEList<?>) getBloc()).basicRemove(otherEnd, msgs);
		case RoboMLPackage.IF__THEN_PART:
			return ((InternalEList<?>) getThenPart()).basicRemove(otherEnd, msgs);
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
		case RoboMLPackage.IF__BLOC:
			return getBloc();
		case RoboMLPackage.IF__THEN_PART:
			return getThenPart();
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
		case RoboMLPackage.IF__BLOC:
			getBloc().clear();
			getBloc().addAll((Collection<? extends Bloc>) newValue);
			return;
		case RoboMLPackage.IF__THEN_PART:
			getThenPart().clear();
			getThenPart().addAll((Collection<? extends Bloc>) newValue);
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
		case RoboMLPackage.IF__BLOC:
			getBloc().clear();
			return;
		case RoboMLPackage.IF__THEN_PART:
			getThenPart().clear();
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
		case RoboMLPackage.IF__BLOC:
			return bloc != null && !bloc.isEmpty();
		case RoboMLPackage.IF__THEN_PART:
			return thenPart != null && !thenPart.isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //IfImpl
