.class public final Lb1/c;
.super LA/G;
.source "SourceFile"


# instance fields
.field public final f:Lb1/b;


# direct methods
.method public constructor <init>(Lcom/ar/music/app/MainActivity;)V
    .locals 1

    const/16 v0, 0x15

    invoke-direct {p0, v0, p1}, LA/G;-><init>(ILjava/lang/Object;)V

    new-instance v0, Lb1/b;

    invoke-direct {v0, p0, p1}, Lb1/b;-><init>(Lb1/c;Lcom/ar/music/app/MainActivity;)V

    iput-object v0, p0, Lb1/c;->f:Lb1/b;

    return-void
.end method


# virtual methods
.method public final o()V
    .locals 3

    iget-object v0, p0, LA/G;->e:Ljava/lang/Object;

    check-cast v0, Lcom/ar/music/app/MainActivity;

    invoke-virtual {v0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v1

    const-string v2, "activity.theme"

    invoke-static {v2, v1}, LE2/l;->d(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v2, Landroid/util/TypedValue;

    invoke-direct {v2}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {p0, v1, v2}, LA/G;->y(Landroid/content/res/Resources$Theme;Landroid/util/TypedValue;)V

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    iget-object v1, p0, Lb1/c;->f:Lb1/b;

    invoke-virtual {v0, v1}, Landroid/view/ViewGroup;->setOnHierarchyChangeListener(Landroid/view/ViewGroup$OnHierarchyChangeListener;)V

    return-void
.end method
