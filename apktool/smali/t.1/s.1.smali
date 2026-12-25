.class public final Lt/s;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:LV/q;

.field public final synthetic f:LV/d;

.field public final synthetic g:Z

.field public final synthetic h:LR/a;

.field public final synthetic i:I


# direct methods
.method public constructor <init>(LV/q;LV/d;ZLR/a;I)V
    .locals 0

    iput-object p1, p0, Lt/s;->e:LV/q;

    iput-object p2, p0, Lt/s;->f:LV/d;

    iput-boolean p3, p0, Lt/s;->g:Z

    iput-object p4, p0, Lt/s;->h:LR/a;

    iput p5, p0, Lt/s;->i:I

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

    iget p1, p0, Lt/s;->i:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v5

    iget-object v3, p0, Lt/s;->h:LR/a;

    iget-object v0, p0, Lt/s;->e:LV/q;

    iget-object v1, p0, Lt/s;->f:LV/d;

    iget-boolean v2, p0, Lt/s;->g:Z

    invoke-static/range {v0 .. v5}, Lt/b;->a(LV/q;LV/d;ZLR/a;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
