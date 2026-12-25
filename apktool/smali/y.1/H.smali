.class public final Ly/H;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:LC/X;

.field public final synthetic f:Z

.field public final synthetic g:I


# direct methods
.method public constructor <init>(LC/X;ZI)V
    .locals 0

    iput-object p1, p0, Ly/H;->e:LC/X;

    iput-boolean p2, p0, Ly/H;->f:Z

    iput p3, p0, Ly/H;->g:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p2, p0, Ly/H;->g:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LJ/d;->Z(I)I

    move-result p2

    iget-object v0, p0, Ly/H;->e:LC/X;

    iget-boolean v1, p0, Ly/H;->f:Z

    invoke-static {v0, v1, p1, p2}, Ly/X;->h(LC/X;ZLJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
