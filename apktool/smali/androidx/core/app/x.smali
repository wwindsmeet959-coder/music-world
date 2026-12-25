.class public final Landroidx/core/app/x;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/core/app/a;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Landroid/app/Notification$Builder;

.field public final c:Landroidx/core/app/g;

.field public final d:Landroid/os/Bundle;


# direct methods
.method public constructor <init>(Landroidx/core/app/g;)V
    .locals 18

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    new-instance v2, Landroid/os/Bundle;

    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    iput-object v2, v0, Landroidx/core/app/x;->d:Landroid/os/Bundle;

    iput-object v1, v0, Landroidx/core/app/x;->c:Landroidx/core/app/g;

    iget-object v2, v1, Landroidx/core/app/g;->a:Landroid/content/Context;

    iput-object v2, v0, Landroidx/core/app/x;->a:Landroid/content/Context;

    new-instance v3, Landroid/app/Notification$Builder;

    iget-object v4, v1, Landroidx/core/app/g;->r:Ljava/lang/String;

    invoke-direct {v3, v2, v4}, Landroid/app/Notification$Builder;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    iput-object v3, v0, Landroidx/core/app/x;->b:Landroid/app/Notification$Builder;

    iget-object v5, v1, Landroidx/core/app/g;->u:Landroid/app/Notification;

    iget-wide v6, v5, Landroid/app/Notification;->when:J

    invoke-virtual {v3, v6, v7}, Landroid/app/Notification$Builder;->setWhen(J)Landroid/app/Notification$Builder;

    move-result-object v6

    iget v7, v5, Landroid/app/Notification;->icon:I

    iget v8, v5, Landroid/app/Notification;->iconLevel:I

    invoke-virtual {v6, v7, v8}, Landroid/app/Notification$Builder;->setSmallIcon(II)Landroid/app/Notification$Builder;

    move-result-object v6

    iget-object v7, v5, Landroid/app/Notification;->contentView:Landroid/widget/RemoteViews;

    invoke-virtual {v6, v7}, Landroid/app/Notification$Builder;->setContent(Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    move-result-object v6

    iget-object v7, v5, Landroid/app/Notification;->tickerText:Ljava/lang/CharSequence;

    const/4 v8, 0x0

    invoke-virtual {v6, v7, v8}, Landroid/app/Notification$Builder;->setTicker(Ljava/lang/CharSequence;Landroid/widget/RemoteViews;)Landroid/app/Notification$Builder;

    move-result-object v6

    iget-object v7, v5, Landroid/app/Notification;->vibrate:[J

    invoke-virtual {v6, v7}, Landroid/app/Notification$Builder;->setVibrate([J)Landroid/app/Notification$Builder;

    move-result-object v6

    iget v7, v5, Landroid/app/Notification;->ledARGB:I

    iget v9, v5, Landroid/app/Notification;->ledOnMS:I

    iget v10, v5, Landroid/app/Notification;->ledOffMS:I

    invoke-virtual {v6, v7, v9, v10}, Landroid/app/Notification$Builder;->setLights(III)Landroid/app/Notification$Builder;

    move-result-object v6

    iget v7, v5, Landroid/app/Notification;->flags:I

    const/4 v9, 0x2

    and-int/2addr v7, v9

    const/4 v10, 0x1

    const/4 v11, 0x0

    if-eqz v7, :cond_0

    move v7, v10

    goto :goto_0

    :cond_0
    move v7, v11

    :goto_0
    invoke-virtual {v6, v7}, Landroid/app/Notification$Builder;->setOngoing(Z)Landroid/app/Notification$Builder;

    move-result-object v6

    iget v7, v5, Landroid/app/Notification;->flags:I

    and-int/lit8 v7, v7, 0x8

    if-eqz v7, :cond_1

    move v7, v10

    goto :goto_1

    :cond_1
    move v7, v11

    :goto_1
    invoke-virtual {v6, v7}, Landroid/app/Notification$Builder;->setOnlyAlertOnce(Z)Landroid/app/Notification$Builder;

    move-result-object v6

    iget v7, v5, Landroid/app/Notification;->flags:I

    and-int/lit8 v7, v7, 0x10

    if-eqz v7, :cond_2

    move v7, v10

    goto :goto_2

    :cond_2
    move v7, v11

    :goto_2
    invoke-virtual {v6, v7}, Landroid/app/Notification$Builder;->setAutoCancel(Z)Landroid/app/Notification$Builder;

    move-result-object v6

    iget v7, v5, Landroid/app/Notification;->defaults:I

    invoke-virtual {v6, v7}, Landroid/app/Notification$Builder;->setDefaults(I)Landroid/app/Notification$Builder;

    move-result-object v6

    iget-object v7, v1, Landroidx/core/app/g;->e:Ljava/lang/CharSequence;

    invoke-virtual {v6, v7}, Landroid/app/Notification$Builder;->setContentTitle(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    move-result-object v6

    iget-object v7, v1, Landroidx/core/app/g;->f:Ljava/lang/CharSequence;

    invoke-virtual {v6, v7}, Landroid/app/Notification$Builder;->setContentText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    move-result-object v6

    invoke-virtual {v6, v8}, Landroid/app/Notification$Builder;->setContentInfo(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    move-result-object v6

    iget-object v7, v1, Landroidx/core/app/g;->g:Landroid/app/PendingIntent;

    invoke-virtual {v6, v7}, Landroid/app/Notification$Builder;->setContentIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    move-result-object v6

    iget-object v7, v5, Landroid/app/Notification;->deleteIntent:Landroid/app/PendingIntent;

    invoke-virtual {v6, v7}, Landroid/app/Notification$Builder;->setDeleteIntent(Landroid/app/PendingIntent;)Landroid/app/Notification$Builder;

    move-result-object v6

    iget v7, v5, Landroid/app/Notification;->flags:I

    and-int/lit16 v7, v7, 0x80

    if-eqz v7, :cond_3

    move v7, v10

    goto :goto_3

    :cond_3
    move v7, v11

    :goto_3
    invoke-virtual {v6, v8, v7}, Landroid/app/Notification$Builder;->setFullScreenIntent(Landroid/app/PendingIntent;Z)Landroid/app/Notification$Builder;

    move-result-object v6

    invoke-virtual {v6, v11}, Landroid/app/Notification$Builder;->setNumber(I)Landroid/app/Notification$Builder;

    move-result-object v6

    iget v7, v1, Landroidx/core/app/g;->l:I

    iget v12, v1, Landroidx/core/app/g;->m:I

    iget-boolean v13, v1, Landroidx/core/app/g;->n:Z

    invoke-virtual {v6, v7, v12, v13}, Landroid/app/Notification$Builder;->setProgress(IIZ)Landroid/app/Notification$Builder;

    iget-object v6, v1, Landroidx/core/app/g;->h:Landroidx/core/graphics/drawable/IconCompat;

    if-nez v6, :cond_4

    move-object v2, v8

    goto :goto_4

    :cond_4
    invoke-virtual {v6, v2}, Landroidx/core/graphics/drawable/IconCompat;->h(Landroid/content/Context;)Landroid/graphics/drawable/Icon;

    move-result-object v2

    :goto_4
    invoke-virtual {v3, v2}, Landroid/app/Notification$Builder;->setLargeIcon(Landroid/graphics/drawable/Icon;)Landroid/app/Notification$Builder;

    invoke-virtual {v3, v8}, Landroid/app/Notification$Builder;->setSubText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    move-result-object v2

    iget-boolean v3, v1, Landroidx/core/app/g;->j:Z

    invoke-virtual {v2, v3}, Landroid/app/Notification$Builder;->setUsesChronometer(Z)Landroid/app/Notification$Builder;

    move-result-object v2

    invoke-virtual {v2, v11}, Landroid/app/Notification$Builder;->setPriority(I)Landroid/app/Notification$Builder;

    iget-object v2, v1, Landroidx/core/app/g;->k:Landroidx/core/app/v;

    instance-of v3, v2, Landroidx/core/app/l;

    if-eqz v3, :cond_e

    check-cast v2, Landroidx/core/app/l;

    iget-object v3, v2, Landroidx/core/app/l;->d:Landroid/app/PendingIntent;

    const v13, 0x7f060008

    if-nez v3, :cond_5

    iget-object v15, v2, Landroidx/core/app/l;->h:Ljava/lang/Integer;

    iget-object v3, v2, Landroidx/core/app/l;->e:Landroid/app/PendingIntent;

    const v14, 0x7f0b0005

    const v16, 0x7f040003

    move-object v12, v2

    move-object/from16 v17, v3

    invoke-virtual/range {v12 .. v17}, Landroidx/core/app/l;->c(IILjava/lang/Integer;ILandroid/app/PendingIntent;)Landroidx/core/app/b;

    move-result-object v3

    goto :goto_5

    :cond_5
    iget-object v15, v2, Landroidx/core/app/l;->h:Ljava/lang/Integer;

    const v16, 0x7f040003

    const v14, 0x7f0b0004

    move-object v12, v2

    move-object/from16 v17, v3

    invoke-virtual/range {v12 .. v17}, Landroidx/core/app/l;->c(IILjava/lang/Integer;ILandroid/app/PendingIntent;)Landroidx/core/app/b;

    move-result-object v3

    :goto_5
    iget-object v6, v2, Landroidx/core/app/l;->c:Landroid/app/PendingIntent;

    if-nez v6, :cond_6

    move-object v6, v8

    goto :goto_a

    :cond_6
    iget-boolean v7, v2, Landroidx/core/app/l;->f:Z

    if-eqz v7, :cond_7

    const v12, 0x7f060006

    :goto_6
    move v13, v12

    goto :goto_7

    :cond_7
    const v12, 0x7f060004

    goto :goto_6

    :goto_7
    if-eqz v7, :cond_8

    const v7, 0x7f0b0003

    :goto_8
    move v14, v7

    goto :goto_9

    :cond_8
    const v7, 0x7f0b0002

    goto :goto_8

    :goto_9
    iget-object v15, v2, Landroidx/core/app/l;->g:Ljava/lang/Integer;

    const v16, 0x7f040002

    move-object v12, v2

    move-object/from16 v17, v6

    invoke-virtual/range {v12 .. v17}, Landroidx/core/app/l;->c(IILjava/lang/Integer;ILandroid/app/PendingIntent;)Landroidx/core/app/b;

    move-result-object v6

    :goto_a
    new-instance v7, Ljava/util/ArrayList;

    const/4 v12, 0x3

    invoke-direct {v7, v12}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v7, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v2, v2, Landroidx/core/app/v;->mBuilder:Landroidx/core/app/g;

    iget-object v2, v2, Landroidx/core/app/g;->b:Ljava/util/ArrayList;

    if-eqz v2, :cond_c

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_9
    :goto_b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_c

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/core/app/b;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v12, "key_action_priority"

    iget-object v13, v3, Landroidx/core/app/b;->a:Landroid/os/Bundle;

    invoke-virtual {v13, v12}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    move-result v12

    if-eqz v12, :cond_a

    goto :goto_c

    :cond_a
    if-le v9, v10, :cond_b

    invoke-virtual {v7, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v9, v9, -0x1

    :cond_b
    :goto_c
    if-eqz v6, :cond_9

    if-ne v9, v10, :cond_9

    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v9, v9, -0x1

    goto :goto_b

    :cond_c
    if-eqz v6, :cond_d

    if-lt v9, v10, :cond_d

    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_d
    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_d
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_f

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/core/app/b;

    invoke-virtual {v0, v3}, Landroidx/core/app/x;->a(Landroidx/core/app/b;)V

    goto :goto_d

    :cond_e
    iget-object v2, v1, Landroidx/core/app/g;->b:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_e
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_f

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/core/app/b;

    invoke-virtual {v0, v3}, Landroidx/core/app/x;->a(Landroidx/core/app/b;)V

    goto :goto_e

    :cond_f
    iget-object v2, v1, Landroidx/core/app/g;->p:Landroid/os/Bundle;

    if-eqz v2, :cond_10

    iget-object v3, v0, Landroidx/core/app/x;->d:Landroid/os/Bundle;

    invoke-virtual {v3, v2}, Landroid/os/Bundle;->putAll(Landroid/os/Bundle;)V

    :cond_10
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    iget-object v3, v0, Landroidx/core/app/x;->b:Landroid/app/Notification$Builder;

    iget-boolean v6, v1, Landroidx/core/app/g;->i:Z

    invoke-virtual {v3, v6}, Landroid/app/Notification$Builder;->setShowWhen(Z)Landroid/app/Notification$Builder;

    iget-object v3, v0, Landroidx/core/app/x;->b:Landroid/app/Notification$Builder;

    invoke-virtual {v3, v11}, Landroid/app/Notification$Builder;->setLocalOnly(Z)Landroid/app/Notification$Builder;

    iget-object v3, v0, Landroidx/core/app/x;->b:Landroid/app/Notification$Builder;

    iget-object v6, v1, Landroidx/core/app/g;->o:Ljava/lang/String;

    invoke-virtual {v3, v6}, Landroid/app/Notification$Builder;->setGroup(Ljava/lang/String;)Landroid/app/Notification$Builder;

    iget-object v3, v0, Landroidx/core/app/x;->b:Landroid/app/Notification$Builder;

    invoke-virtual {v3, v8}, Landroid/app/Notification$Builder;->setSortKey(Ljava/lang/String;)Landroid/app/Notification$Builder;

    iget-object v3, v0, Landroidx/core/app/x;->b:Landroid/app/Notification$Builder;

    invoke-virtual {v3, v11}, Landroid/app/Notification$Builder;->setGroupSummary(Z)Landroid/app/Notification$Builder;

    iget-object v3, v0, Landroidx/core/app/x;->b:Landroid/app/Notification$Builder;

    invoke-virtual {v3, v8}, Landroid/app/Notification$Builder;->setCategory(Ljava/lang/String;)Landroid/app/Notification$Builder;

    iget-object v3, v0, Landroidx/core/app/x;->b:Landroid/app/Notification$Builder;

    invoke-virtual {v3, v11}, Landroid/app/Notification$Builder;->setColor(I)Landroid/app/Notification$Builder;

    iget-object v3, v0, Landroidx/core/app/x;->b:Landroid/app/Notification$Builder;

    iget v6, v1, Landroidx/core/app/g;->q:I

    invoke-virtual {v3, v6}, Landroid/app/Notification$Builder;->setVisibility(I)Landroid/app/Notification$Builder;

    iget-object v3, v0, Landroidx/core/app/x;->b:Landroid/app/Notification$Builder;

    invoke-virtual {v3, v8}, Landroid/app/Notification$Builder;->setPublicVersion(Landroid/app/Notification;)Landroid/app/Notification$Builder;

    iget-object v3, v0, Landroidx/core/app/x;->b:Landroid/app/Notification$Builder;

    iget-object v6, v5, Landroid/app/Notification;->sound:Landroid/net/Uri;

    iget-object v5, v5, Landroid/app/Notification;->audioAttributes:Landroid/media/AudioAttributes;

    invoke-virtual {v3, v6, v5}, Landroid/app/Notification$Builder;->setSound(Landroid/net/Uri;Landroid/media/AudioAttributes;)Landroid/app/Notification$Builder;

    iget-object v3, v1, Landroidx/core/app/g;->v:Ljava/util/ArrayList;

    iget-object v5, v1, Landroidx/core/app/g;->c:Ljava/util/ArrayList;

    const/16 v6, 0x1c

    if-ge v2, v6, :cond_17

    if-nez v5, :cond_11

    move-object v2, v8

    goto :goto_11

    :cond_11
    new-instance v2, Ljava/util/ArrayList;

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v7

    invoke-direct {v2, v7}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_f
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_14

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Landroidx/core/app/D;

    iget-object v10, v9, Landroidx/core/app/D;->c:Ljava/lang/String;

    if-eqz v10, :cond_12

    goto :goto_10

    :cond_12
    iget-object v9, v9, Landroidx/core/app/D;->a:Ljava/lang/CharSequence;

    if-eqz v9, :cond_13

    new-instance v10, Ljava/lang/StringBuilder;

    const-string v12, "name:"

    invoke-direct {v10, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    goto :goto_10

    :cond_13
    const-string v10, ""

    :goto_10
    invoke-virtual {v2, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_f

    :cond_14
    :goto_11
    if-nez v2, :cond_15

    goto :goto_12

    :cond_15
    if-nez v3, :cond_16

    move-object v3, v2

    goto :goto_12

    :cond_16
    new-instance v7, Ll/f;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v9

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v10

    add-int/2addr v10, v9

    invoke-direct {v7, v10}, Ll/f;-><init>(I)V

    invoke-virtual {v7, v2}, Ll/f;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {v7, v3}, Ll/f;->addAll(Ljava/util/Collection;)Z

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3, v7}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    :cond_17
    :goto_12
    if-eqz v3, :cond_18

    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_18

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_13
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_18

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    iget-object v7, v0, Landroidx/core/app/x;->b:Landroid/app/Notification$Builder;

    invoke-virtual {v7, v3}, Landroid/app/Notification$Builder;->addPerson(Ljava/lang/String;)Landroid/app/Notification$Builder;

    goto :goto_13

    :cond_18
    iget-object v2, v1, Landroidx/core/app/g;->d:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-lez v3, :cond_21

    iget-object v3, v1, Landroidx/core/app/g;->p:Landroid/os/Bundle;

    if-nez v3, :cond_19

    new-instance v3, Landroid/os/Bundle;

    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    iput-object v3, v1, Landroidx/core/app/g;->p:Landroid/os/Bundle;

    :cond_19
    iget-object v3, v1, Landroidx/core/app/g;->p:Landroid/os/Bundle;

    const-string v7, "android.car.EXTENSIONS"

    invoke-virtual {v3, v7}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v3

    if-nez v3, :cond_1a

    new-instance v3, Landroid/os/Bundle;

    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    :cond_1a
    new-instance v9, Landroid/os/Bundle;

    invoke-direct {v9, v3}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    new-instance v10, Landroid/os/Bundle;

    invoke-direct {v10}, Landroid/os/Bundle;-><init>()V

    move v12, v11

    :goto_14
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v13

    if-ge v12, v13, :cond_1f

    invoke-static {v12}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v2, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Landroidx/core/app/b;

    new-instance v15, Landroid/os/Bundle;

    invoke-direct {v15}, Landroid/os/Bundle;-><init>()V

    invoke-virtual {v14}, Landroidx/core/app/b;->a()Landroidx/core/graphics/drawable/IconCompat;

    move-result-object v16

    if-eqz v16, :cond_1b

    invoke-virtual/range {v16 .. v16}, Landroidx/core/graphics/drawable/IconCompat;->e()I

    move-result v16

    move/from16 v6, v16

    goto :goto_15

    :cond_1b
    move v6, v11

    :goto_15
    const-string v8, "icon"

    invoke-virtual {v15, v8, v6}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    const-string v6, "title"

    iget-object v8, v14, Landroidx/core/app/b;->g:Ljava/lang/CharSequence;

    invoke-virtual {v15, v6, v8}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    const-string v6, "actionIntent"

    iget-object v8, v14, Landroidx/core/app/b;->h:Landroid/app/PendingIntent;

    invoke-virtual {v15, v6, v8}, Landroid/os/Bundle;->putParcelable(Ljava/lang/String;Landroid/os/Parcelable;)V

    iget-object v6, v14, Landroidx/core/app/b;->a:Landroid/os/Bundle;

    if-eqz v6, :cond_1c

    new-instance v8, Landroid/os/Bundle;

    invoke-direct {v8, v6}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    goto :goto_16

    :cond_1c
    new-instance v8, Landroid/os/Bundle;

    invoke-direct {v8}, Landroid/os/Bundle;-><init>()V

    :goto_16
    const-string v6, "android.support.allowGeneratedReplies"

    iget-boolean v11, v14, Landroidx/core/app/b;->d:Z

    invoke-virtual {v8, v6, v11}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    const-string v6, "extras"

    invoke-virtual {v15, v6, v8}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    iget-object v6, v14, Landroidx/core/app/b;->c:[Landroidx/core/app/E;

    if-nez v6, :cond_1d

    const/4 v8, 0x0

    goto :goto_17

    :cond_1d
    array-length v8, v6

    new-array v8, v8, [Landroid/os/Bundle;

    array-length v11, v6

    if-gtz v11, :cond_1e

    :goto_17
    const-string v6, "remoteInputs"

    invoke-virtual {v15, v6, v8}, Landroid/os/Bundle;->putParcelableArray(Ljava/lang/String;[Landroid/os/Parcelable;)V

    const-string v6, "showsUserInterface"

    iget-boolean v8, v14, Landroidx/core/app/b;->e:Z

    invoke-virtual {v15, v6, v8}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    const-string v6, "semanticAction"

    const/4 v8, 0x0

    invoke-virtual {v15, v6, v8}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    invoke-virtual {v10, v13, v15}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    add-int/lit8 v12, v12, 0x1

    move v11, v8

    const/16 v6, 0x1c

    const/4 v8, 0x0

    goto :goto_14

    :cond_1e
    const/4 v8, 0x0

    aget-object v1, v6, v8

    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    const/4 v1, 0x0

    throw v1

    :cond_1f
    const-string v2, "invisible_actions"

    invoke-virtual {v3, v2, v10}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    invoke-virtual {v9, v2, v10}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    iget-object v2, v1, Landroidx/core/app/g;->p:Landroid/os/Bundle;

    if-nez v2, :cond_20

    new-instance v2, Landroid/os/Bundle;

    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    iput-object v2, v1, Landroidx/core/app/g;->p:Landroid/os/Bundle;

    :cond_20
    iget-object v2, v1, Landroidx/core/app/g;->p:Landroid/os/Bundle;

    invoke-virtual {v2, v7, v3}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    iget-object v2, v0, Landroidx/core/app/x;->d:Landroid/os/Bundle;

    invoke-virtual {v2, v7, v9}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V

    :cond_21
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    iget-object v3, v0, Landroidx/core/app/x;->b:Landroid/app/Notification$Builder;

    iget-object v6, v1, Landroidx/core/app/g;->p:Landroid/os/Bundle;

    invoke-virtual {v3, v6}, Landroid/app/Notification$Builder;->setExtras(Landroid/os/Bundle;)Landroid/app/Notification$Builder;

    iget-object v3, v0, Landroidx/core/app/x;->b:Landroid/app/Notification$Builder;

    const/4 v6, 0x0

    invoke-virtual {v3, v6}, Landroid/app/Notification$Builder;->setRemoteInputHistory([Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    iget-object v3, v0, Landroidx/core/app/x;->b:Landroid/app/Notification$Builder;

    const/4 v7, 0x0

    invoke-virtual {v3, v7}, Landroid/app/Notification$Builder;->setBadgeIconType(I)Landroid/app/Notification$Builder;

    iget-object v3, v0, Landroidx/core/app/x;->b:Landroid/app/Notification$Builder;

    invoke-virtual {v3, v6}, Landroid/app/Notification$Builder;->setSettingsText(Ljava/lang/CharSequence;)Landroid/app/Notification$Builder;

    iget-object v3, v0, Landroidx/core/app/x;->b:Landroid/app/Notification$Builder;

    invoke-virtual {v3, v6}, Landroid/app/Notification$Builder;->setShortcutId(Ljava/lang/String;)Landroid/app/Notification$Builder;

    iget-object v3, v0, Landroidx/core/app/x;->b:Landroid/app/Notification$Builder;

    const-wide/16 v6, 0x0

    invoke-virtual {v3, v6, v7}, Landroid/app/Notification$Builder;->setTimeoutAfter(J)Landroid/app/Notification$Builder;

    iget-object v3, v0, Landroidx/core/app/x;->b:Landroid/app/Notification$Builder;

    const/4 v6, 0x0

    invoke-virtual {v3, v6}, Landroid/app/Notification$Builder;->setGroupAlertBehavior(I)Landroid/app/Notification$Builder;

    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_22

    iget-object v3, v0, Landroidx/core/app/x;->b:Landroid/app/Notification$Builder;

    const/4 v4, 0x0

    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setSound(Landroid/net/Uri;)Landroid/app/Notification$Builder;

    move-result-object v3

    invoke-virtual {v3, v6}, Landroid/app/Notification$Builder;->setDefaults(I)Landroid/app/Notification$Builder;

    move-result-object v3

    invoke-virtual {v3, v6, v6, v6}, Landroid/app/Notification$Builder;->setLights(III)Landroid/app/Notification$Builder;

    move-result-object v3

    invoke-virtual {v3, v4}, Landroid/app/Notification$Builder;->setVibrate([J)Landroid/app/Notification$Builder;

    :cond_22
    const/16 v3, 0x1c

    if-lt v2, v3, :cond_23

    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_18
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_23

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/core/app/D;

    iget-object v4, v0, Landroidx/core/app/x;->b:Landroid/app/Notification$Builder;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v3}, LV0/a;->n(Landroidx/core/app/D;)Landroid/app/Person;

    move-result-object v3

    invoke-static {v4, v3}, LV0/a;->a(Landroid/app/Notification$Builder;Landroid/app/Person;)V

    goto :goto_18

    :cond_23
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1d

    if-lt v2, v3, :cond_24

    iget-object v3, v0, Landroidx/core/app/x;->b:Landroid/app/Notification$Builder;

    iget-boolean v4, v1, Landroidx/core/app/g;->t:Z

    invoke-static {v3, v4}, LX0/b;->b(Landroid/app/Notification$Builder;Z)V

    iget-object v3, v0, Landroidx/core/app/x;->b:Landroid/app/Notification$Builder;

    invoke-static {v3}, LX0/b;->c(Landroid/app/Notification$Builder;)V

    :cond_24
    const/16 v3, 0x1f

    if-lt v2, v3, :cond_25

    iget v1, v1, Landroidx/core/app/g;->s:I

    if-eqz v1, :cond_25

    iget-object v2, v0, Landroidx/core/app/x;->b:Landroid/app/Notification$Builder;

    invoke-static {v2, v1}, Landroidx/core/app/w;->b(Landroid/app/Notification$Builder;I)V

    :cond_25
    return-void
.end method


# virtual methods
.method public final a(Landroidx/core/app/b;)V
    .locals 6

    invoke-virtual {p1}, Landroidx/core/app/b;->a()Landroidx/core/graphics/drawable/IconCompat;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0, v1}, Landroidx/core/graphics/drawable/IconCompat;->h(Landroid/content/Context;)Landroid/graphics/drawable/Icon;

    move-result-object v0

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    new-instance v2, Landroid/app/Notification$Action$Builder;

    iget-object v3, p1, Landroidx/core/app/b;->g:Ljava/lang/CharSequence;

    iget-object v4, p1, Landroidx/core/app/b;->h:Landroid/app/PendingIntent;

    invoke-direct {v2, v0, v3, v4}, Landroid/app/Notification$Action$Builder;-><init>(Landroid/graphics/drawable/Icon;Ljava/lang/CharSequence;Landroid/app/PendingIntent;)V

    const/4 v0, 0x0

    iget-object v3, p1, Landroidx/core/app/b;->c:[Landroidx/core/app/E;

    if-eqz v3, :cond_2

    array-length v4, v3

    new-array v4, v4, [Landroid/app/RemoteInput;

    array-length v5, v3

    if-gtz v5, :cond_1

    array-length v1, v4

    move v3, v0

    :goto_1
    if-ge v3, v1, :cond_2

    aget-object v5, v4, v3

    invoke-virtual {v2, v5}, Landroid/app/Notification$Action$Builder;->addRemoteInput(Landroid/app/RemoteInput;)Landroid/app/Notification$Action$Builder;

    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_1
    aget-object p1, v3, v0

    new-instance p1, Landroid/app/RemoteInput$Builder;

    throw v1

    :cond_2
    iget-object v1, p1, Landroidx/core/app/b;->a:Landroid/os/Bundle;

    if-eqz v1, :cond_3

    new-instance v3, Landroid/os/Bundle;

    invoke-direct {v3, v1}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    goto :goto_2

    :cond_3
    new-instance v3, Landroid/os/Bundle;

    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    :goto_2
    iget-boolean v1, p1, Landroidx/core/app/b;->d:Z

    const-string v4, "android.support.allowGeneratedReplies"

    invoke-virtual {v3, v4, v1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-virtual {v2, v1}, Landroid/app/Notification$Action$Builder;->setAllowGeneratedReplies(Z)Landroid/app/Notification$Action$Builder;

    const-string v1, "android.support.action.semanticAction"

    invoke-virtual {v3, v1, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    const/16 v0, 0x1c

    if-lt v4, v0, :cond_4

    invoke-static {v2}, LV0/a;->m(Landroid/app/Notification$Action$Builder;)V

    :cond_4
    const/16 v0, 0x1d

    if-lt v4, v0, :cond_5

    invoke-static {v2}, LX0/b;->d(Landroid/app/Notification$Action$Builder;)V

    :cond_5
    const/16 v0, 0x1f

    if-lt v4, v0, :cond_6

    invoke-static {v2}, Landroidx/core/app/w;->a(Landroid/app/Notification$Action$Builder;)V

    :cond_6
    const-string v0, "android.support.action.showsUserInterface"

    iget-boolean p1, p1, Landroidx/core/app/b;->e:Z

    invoke-virtual {v3, v0, p1}, Landroid/os/BaseBundle;->putBoolean(Ljava/lang/String;Z)V

    invoke-virtual {v2, v3}, Landroid/app/Notification$Action$Builder;->addExtras(Landroid/os/Bundle;)Landroid/app/Notification$Action$Builder;

    invoke-virtual {v2}, Landroid/app/Notification$Action$Builder;->build()Landroid/app/Notification$Action;

    move-result-object p1

    iget-object v0, p0, Landroidx/core/app/x;->b:Landroid/app/Notification$Builder;

    invoke-virtual {v0, p1}, Landroid/app/Notification$Builder;->addAction(Landroid/app/Notification$Action;)Landroid/app/Notification$Builder;

    return-void
.end method
