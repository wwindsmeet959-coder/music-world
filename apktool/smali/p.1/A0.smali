.class public final Lp/A0;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# static fields
.field public static final e:Lp/A0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lp/A0;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LE2/m;-><init>(I)V

    sput-object v0, Lp/A0;->e:Lp/A0;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LS/b;

    check-cast p2, Lp/C0;

    iget-object p1, p2, Lp/C0;->a:LJ/g0;

    invoke-virtual {p1}, LJ/g0;->f()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1
.end method
