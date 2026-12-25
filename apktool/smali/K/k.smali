.class public final LK/k;
.super LK/C;
.source "SourceFile"


# static fields
.field public static final c:LK/k;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LK/k;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2, v2}, LK/C;-><init>(III)V

    sput-object v0, LK/k;->c:LK/k;

    return-void
.end method


# virtual methods
.method public final a(LC/o;LI0/h;LJ/H0;LJ/t;)V
    .locals 0

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, LC/o;->e(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LJ/c;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p3, p1}, LJ/H0;->c(LJ/c;)I

    move-result p1

    invoke-virtual {p3, p1}, LJ/H0;->k(I)V

    return-void
.end method

.method public final c(I)Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    invoke-static {p1, v0}, Landroid/support/v4/media/session/b;->I(II)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string p1, "anchor"

    goto :goto_0

    :cond_0
    invoke-super {p0, p1}, LK/C;->c(I)Ljava/lang/String;

    move-result-object p1

    :goto_0
    return-object p1
.end method
