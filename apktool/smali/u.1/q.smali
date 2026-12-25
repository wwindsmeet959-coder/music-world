.class public final Lu/q;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# static fields
.field public static final e:Lu/q;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lu/q;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LE2/m;-><init>(I)V

    sput-object v0, Lu/q;->e:Lu/q;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LS/b;

    check-cast p2, Lu/w;

    iget-object p1, p2, Lu/w;->d:LF/F;

    iget-object p1, p1, LF/F;->b:Ljava/lang/Object;

    check-cast p1, LJ/g0;

    invoke-virtual {p1}, LJ/g0;->f()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iget-object p2, p2, Lu/w;->d:LF/F;

    iget-object p2, p2, LF/F;->c:Ljava/lang/Object;

    check-cast p2, LJ/g0;

    invoke-virtual {p2}, LJ/g0;->f()I

    move-result p2

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    filled-new-array {p1, p2}, [Ljava/lang/Integer;

    move-result-object p1

    invoke-static {p1}, Lr2/m;->u([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method
