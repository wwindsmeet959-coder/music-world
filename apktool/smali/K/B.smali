.class public final LK/B;
.super LK/C;
.source "SourceFile"


# static fields
.field public static final c:LK/B;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, LK/B;

    const/4 v1, 0x0

    const/4 v2, 0x3

    invoke-direct {v0, v1, v1, v2}, LK/C;-><init>(III)V

    sput-object v0, LK/B;->c:LK/B;

    return-void
.end method


# virtual methods
.method public final a(LC/o;LI0/h;LJ/H0;LJ/t;)V
    .locals 0

    invoke-virtual {p2}, LI0/h;->k()Ljava/lang/Object;

    move-result-object p1

    const-string p2, "null cannot be cast to non-null type androidx.compose.runtime.ComposeNodeLifecycleCallback"

    invoke-static {p2, p1}, LE2/l;->c(Ljava/lang/String;Ljava/lang/Object;)V

    check-cast p1, LJ/j;

    invoke-interface {p1}, LJ/j;->a()V

    return-void
.end method
