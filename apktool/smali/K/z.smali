.class public final LK/z;
.super LK/C;
.source "SourceFile"


# static fields
.field public static final c:LK/z;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, LK/z;

    const/4 v1, 0x2

    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-direct {v0, v3, v1, v2}, LK/C;-><init>(III)V

    sput-object v0, LK/z;->c:LK/z;

    return-void
.end method


# virtual methods
.method public final a(LC/o;LI0/h;LJ/H0;LJ/t;)V
    .locals 0

    const/4 p3, 0x0

    invoke-virtual {p1, p3}, LC/o;->e(I)Ljava/lang/Object;

    move-result-object p3

    const/4 p4, 0x1

    invoke-virtual {p1, p4}, LC/o;->e(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LD2/e;

    invoke-virtual {p2}, LI0/h;->k()Ljava/lang/Object;

    move-result-object p2

    invoke-interface {p1, p2, p3}, LD2/e;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final c(I)Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    invoke-static {p1, v0}, Landroid/support/v4/media/session/b;->I(II)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string p1, "value"

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    invoke-static {p1, v0}, Landroid/support/v4/media/session/b;->I(II)Z

    move-result v0

    if-eqz v0, :cond_1

    const-string p1, "block"

    goto :goto_0

    :cond_1
    invoke-super {p0, p1}, LK/C;->c(I)Ljava/lang/String;

    move-result-object p1

    :goto_0
    return-object p1
.end method
