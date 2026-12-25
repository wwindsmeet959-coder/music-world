.class public final LC/e;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/e;


# instance fields
.field public final synthetic e:LC/n;

.field public final synthetic f:Z

.field public final synthetic g:LO0/f;

.field public final synthetic h:Z

.field public final synthetic i:J

.field public final synthetic j:LV/q;

.field public final synthetic k:I


# direct methods
.method public constructor <init>(LC/n;ZLO0/f;ZJLV/q;I)V
    .locals 0

    iput-object p1, p0, LC/e;->e:LC/n;

    iput-boolean p2, p0, LC/e;->f:Z

    iput-object p3, p0, LC/e;->g:LO0/f;

    iput-boolean p4, p0, LC/e;->h:Z

    iput-wide p5, p0, LC/e;->i:J

    iput-object p7, p0, LC/e;->j:LV/q;

    iput p8, p0, LC/e;->k:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    move-object v7, p1

    check-cast v7, LJ/p;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    iget p1, p0, LC/e;->k:I

    or-int/lit8 p1, p1, 0x1

    invoke-static {p1}, LJ/d;->Z(I)I

    move-result v8

    iget-object v2, p0, LC/e;->g:LO0/f;

    iget-boolean v3, p0, LC/e;->h:Z

    iget-object v0, p0, LC/e;->e:LC/n;

    iget-boolean v1, p0, LC/e;->f:Z

    iget-wide v4, p0, LC/e;->i:J

    iget-object v6, p0, LC/e;->j:LV/q;

    invoke-static/range {v0 .. v8}, Lp3/d;->k(LC/n;ZLO0/f;ZJLV/q;LJ/p;I)V

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
