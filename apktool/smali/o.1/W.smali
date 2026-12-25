.class public final Lo/W;
.super LE2/m;
.source "SourceFile"

# interfaces
.implements LD2/c;


# instance fields
.field public final synthetic e:LE2/w;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Lo/i;

.field public final synthetic h:Lo/r;

.field public final synthetic i:Lo/m;

.field public final synthetic j:F

.field public final synthetic k:LD2/c;


# direct methods
.method public constructor <init>(LE2/w;Ljava/lang/Object;Lo/i;Lo/r;Lo/m;FLD2/c;)V
    .locals 0

    iput-object p1, p0, Lo/W;->e:LE2/w;

    iput-object p2, p0, Lo/W;->f:Ljava/lang/Object;

    iput-object p3, p0, Lo/W;->g:Lo/i;

    iput-object p4, p0, Lo/W;->h:Lo/r;

    iput-object p5, p0, Lo/W;->i:Lo/m;

    iput p6, p0, Lo/W;->j:F

    iput-object p7, p0, Lo/W;->k:LD2/c;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LE2/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->longValue()J

    move-result-wide v10

    new-instance p1, Lo/k;

    iget-object v0, p0, Lo/W;->g:Lo/i;

    invoke-interface {v0}, Lo/i;->d()Lo/n0;

    move-result-object v2

    invoke-interface {v0}, Lo/i;->e()Ljava/lang/Object;

    move-result-object v6

    new-instance v9, LC/G;

    iget-object v0, p0, Lo/W;->i:Lo/m;

    const/4 v1, 0x1

    invoke-direct {v9, v1, v0}, LC/G;-><init>(ILo/m;)V

    iget-object v3, p0, Lo/W;->h:Lo/r;

    iget-object v1, p0, Lo/W;->f:Ljava/lang/Object;

    move-object v0, p1

    move-wide v4, v10

    move-wide v7, v10

    invoke-direct/range {v0 .. v9}, Lo/k;-><init>(Ljava/lang/Object;Lo/n0;Lo/r;JLjava/lang/Object;JLD2/a;)V

    iget v3, p0, Lo/W;->j:F

    iget-object v4, p0, Lo/W;->g:Lo/i;

    iget-object v5, p0, Lo/W;->i:Lo/m;

    iget-object v6, p0, Lo/W;->k:LD2/c;

    move-object v0, p1

    move-wide v1, v10

    invoke-static/range {v0 .. v6}, Lo/e;->h(Lo/k;JFLo/i;Lo/m;LD2/c;)V

    iget-object v0, p0, Lo/W;->e:LE2/w;

    iput-object p1, v0, LE2/w;->d:Ljava/lang/Object;

    sget-object p1, Lq2/y;->a:Lq2/y;

    return-object p1
.end method
