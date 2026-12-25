.class public final Ln/i;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# static fields
.field public static final e:Ln/i;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ln/i;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LE2/m;-><init>(I)V

    sput-object v0, Ln/i;->e:Ln/i;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ln/l;

    check-cast p2, Ln/l;

    if-ne p1, p2, :cond_0

    sget-object p1, Ln/l;->f:Ln/l;

    if-ne p2, p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method
