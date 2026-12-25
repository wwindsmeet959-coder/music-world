.class public final Ly/b;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:LC/n;

.field public final synthetic f:LV/q;

.field public final synthetic g:J

.field public final synthetic h:I


# direct methods
.method public constructor <init>(LC/n;LV/q;JI)V
    .locals 0

    iput-object p1, p0, Ly/b;->e:LC/n;

    iput-object p2, p0, Ly/b;->f:LV/q;

    iput-wide p3, p0, Ly/b;->g:J

    iput p5, p0, Ly/b;->h:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    move-object v4, p1

    check-cast v4, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, Ly/b;->h:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v5

    iget-wide v2, p0, Ly/b;->g:J

    iget-object v0, p0, Ly/b;->e:LC/n;

    iget-object v1, p0, Ly/b;->f:LV/q;

    invoke-static/range {v0 .. v5}, Ly/f;->a(LC/n;LV/q;JLJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
