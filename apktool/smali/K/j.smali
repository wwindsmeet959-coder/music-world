.class public final LK/j;
.super LK/C;
.source "SourceFile"


# static fields
.field public static final c:LK/j;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LK/j;

    const/4 v1, 0x0

    const/4 v2, 0x3

    invoke-direct {v0, v1, v1, v2}, LK/C;-><init>(III)V

    sput-object v0, LK/j;->c:LK/j;

    return-void
.end method


# virtual methods
.method public final a(LC/o;LI0/h;LJ/H0;LJ/t;)V
    .locals 0

    const-string p1, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>"

    invoke-static {p1, p2}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    :goto_0
    iget p1, p3, LJ/H0;->v:I

    if-gez p1, :cond_0

    iget p4, p3, LJ/H0;->u:I

    if-gtz p4, :cond_1

    :cond_0
    if-nez p1, :cond_2

    :cond_1
    invoke-virtual {p3}, LJ/H0;->i()V

    return-void

    :cond_2
    invoke-virtual {p3}, LJ/H0;->D()V

    iget p1, p3, LJ/H0;->v:I

    iget-object p4, p3, LJ/H0;->b:[I

    invoke-virtual {p3, p1}, LJ/H0;->p(I)I

    move-result p1

    invoke-static {p4, p1}, LJ/d;->p([II)Z

    move-result p1

    if-eqz p1, :cond_3

    invoke-virtual {p2}, LI0/h;->B()V

    :cond_3
    invoke-virtual {p3}, LJ/H0;->i()V

    goto :goto_0
.end method
