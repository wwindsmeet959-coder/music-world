.class public final LA/s;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LA/s;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LA/s;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LA/s;->a:LA/s;

    return-void
.end method


# virtual methods
.method public final a(Landroid/view/inputmethod/EditorInfo;)V
    .locals 7

    invoke-static {}, LA/n;->m()Ljava/lang/Class;

    move-result-object v0

    invoke-static {}, LA/n;->x()Ljava/lang/Class;

    move-result-object v1

    invoke-static {}, LA/n;->t()Ljava/lang/Class;

    move-result-object v2

    invoke-static {}, LA/n;->v()Ljava/lang/Class;

    move-result-object v3

    invoke-static {}, LA/n;->z()Ljava/lang/Class;

    move-result-object v4

    invoke-static {}, LA/n;->B()Ljava/lang/Class;

    move-result-object v5

    invoke-static {}, LA/n;->D()Ljava/lang/Class;

    move-result-object v6

    filled-new-array/range {v0 .. v6}, [Ljava/lang/Class;

    move-result-object v0

    invoke-static {v0}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-static {p1, v0}, LA/n;->p(Landroid/view/inputmethod/EditorInfo;Ljava/util/List;)V

    invoke-static {}, LA/n;->m()Ljava/lang/Class;

    move-result-object v0

    invoke-static {}, LA/n;->x()Ljava/lang/Class;

    move-result-object v1

    invoke-static {}, LA/n;->t()Ljava/lang/Class;

    move-result-object v2

    invoke-static {}, LA/n;->v()Ljava/lang/Class;

    move-result-object v3

    filled-new-array {v0, v1, v2, v3}, [Ljava/lang/Class;

    move-result-object v0

    invoke-static {v0}, Lr2/A;->p([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    invoke-static {p1, v0}, LA/n;->q(Landroid/view/inputmethod/EditorInfo;Ljava/util/Set;)V

    return-void
.end method
