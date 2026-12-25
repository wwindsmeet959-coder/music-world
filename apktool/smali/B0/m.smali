.class public final LB0/m;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# static fields
.field public static final e:LB0/m;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LB0/m;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LE2/m;-><init>(I)V

    sput-object v0, LB0/m;->e:LB0/m;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, Lu0/D;

    invoke-virtual {p1}, Lu0/D;->o()LB0/i;

    move-result-object p1

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    iget-boolean p1, p1, LB0/i;->e:Z

    const/4 v1, 0x1

    if-ne p1, v1, :cond_0

    move v0, v1

    :cond_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method
