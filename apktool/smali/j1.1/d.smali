.class public final Lj1/d;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# static fields
.field public static final e:Lj1/d;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lj1/d;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LE2/m;-><init>(I)V

    sput-object v0, Lj1/d;->e:Lj1/d;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, Lu3/z;

    check-cast p2, Lu3/o;

    const-string v0, "path"

    invoke-static {v0, p1}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    const-string v0, "<anonymous parameter 1>"

    invoke-static {v0, p2}, LE2/l;->e(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object p1, p1, Lu3/z;->d:Lu3/k;

    invoke-virtual {p1}, Lu3/k;->p()Ljava/lang/String;

    move-result-object p1

    const/4 p2, 0x1

    invoke-static {p1, p2}, Lu1/c;->h(Ljava/lang/String;Z)Lu3/z;

    move-result-object p1

    iget-object p1, p1, Lu3/z;->d:Lu3/k;

    invoke-virtual {p1}, Lu3/k;->p()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Lh1/Z;

    invoke-direct {p2, p1}, Lh1/Z;-><init>(Ljava/lang/String;)V

    return-object p2
.end method
