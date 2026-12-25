.class public final Lo/E;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LJ/X0;


# instance fields
.field public d:Ljava/lang/Float;

.field public e:Ljava/lang/Float;

.field public final f:LJ/j0;

.field public g:Lo/Z;

.field public h:Z

.field public i:Z

.field public j:J

.field public final synthetic k:Lo/H;


# direct methods
.method public constructor <init>(Lo/H;Ljava/lang/Float;Ljava/lang/Float;Lo/D;)V
    .locals 6

    sget-object v2, Lo/o0;->a:Lo/n0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo/E;->k:Lo/H;

    iput-object p2, p0, Lo/E;->d:Ljava/lang/Float;

    iput-object p3, p0, Lo/E;->e:Ljava/lang/Float;

    sget-object p1, LJ/W;->i:LJ/W;

    invoke-static {p2, p1}, LJ/d;->N(Ljava/lang/Object;LJ/M0;)LJ/j0;

    move-result-object p1

    iput-object p1, p0, Lo/E;->f:LJ/j0;

    new-instance p1, Lo/Z;

    iget-object v3, p0, Lo/E;->d:Ljava/lang/Float;

    iget-object v4, p0, Lo/E;->e:Ljava/lang/Float;

    const/4 v5, 0x0

    move-object v0, p1

    move-object v1, p4

    invoke-direct/range {v0 .. v5}, Lo/Z;-><init>(Lo/l;Lo/n0;Ljava/lang/Object;Ljava/lang/Object;Lo/r;)V

    iput-object p1, p0, Lo/E;->g:Lo/Z;

    return-void
.end method


# virtual methods
.method public final getValue()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lo/E;->f:LJ/j0;

    invoke-virtual {v0}, LJ/j0;->getValue()Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method
