package net.ishchenko.idea.minibatis;

import com.intellij.java.language.psi.PsiClass;
import com.intellij.java.language.psi.PsiMethod;
import consulo.annotation.component.ExtensionImpl;
import consulo.application.ReadAction;
import consulo.language.psi.PsiElement;
import consulo.language.psi.search.DefinitionsScopedSearch;
import consulo.language.psi.search.DefinitionsScopedSearchExecutor;
import consulo.xml.dom.DomElement;
import jakarta.annotation.Nonnull;

import java.util.function.Predicate;

/**
 * @author Max
 * @since 2012-01-04
 */
@ExtensionImpl
public class MyBatis3ProxiesDefinitionsSearcher implements DefinitionsScopedSearchExecutor {
    @Override
    public boolean execute(@Nonnull DefinitionsScopedSearch.SearchParameters searchParameters, @Nonnull Predicate<? super PsiElement> consumer) {
        ReadAction.run(() -> {
            PsiElement element = searchParameters.getElement();

            DomFileElementsFinder finder = element.getProject().getInstance(DomFileElementsFinder.class);
            Predicate<DomElement> processor = domElement -> consumer.test(domElement.getXmlElement());

            if (element instanceof PsiClass psiClass) {
                finder.processMappers(psiClass, processor);
            }
            else if (element instanceof PsiMethod method) {
                finder.processMapperStatements(method, processor);
            }
        });
        return true;
    }
}
